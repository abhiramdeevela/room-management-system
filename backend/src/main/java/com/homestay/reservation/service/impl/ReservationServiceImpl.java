package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.TransactionDto.*;
import com.homestay.reservation.entity.*;
import com.homestay.reservation.exception.BadRequestException;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.*;
import com.homestay.reservation.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private TaxRepository taxRepository;

    @Autowired
    private DiscountRepository discountRepository;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private CheckInRepository checkInRepository;

    @Autowired
    private CheckOutRepository checkOutRepository;

    @Override
    @Transactional
    public ReservationResponse bookRoom(ReservationRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + request.getCustomerId()));

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + request.getPropertyId()));

        if (request.getCheckOut().isBefore(request.getCheckIn()) || request.getCheckOut().isEqual(request.getCheckIn())) {
            throw new BadRequestException("Check-out date must be after check-in date!");
        }

        long nights = ChronoUnit.DAYS.between(request.getCheckIn(), request.getCheckOut());
        BigDecimal nightsMultiplier = BigDecimal.valueOf(nights);

        List<Room> rooms = roomRepository.findAllById(request.getRoomIds());
        if (rooms.size() != request.getRoomIds().size()) {
            throw new ResourceNotFoundException("One or more selected room IDs are invalid!");
        }

        // Verify all rooms are available during the dates
        for (Room room : rooms) {
            List<Room> available = roomRepository.findAvailableRooms(property.getId(), request.getCheckIn(), request.getCheckOut());
            if (!available.contains(room)) {
                throw new BadRequestException("Room number " + room.getRoomNumber() + " is already booked during these dates!");
            }
        }

        // Fetch active taxes
        List<Tax> taxes = new ArrayList<>();
        if (request.getTaxIds() != null && !request.getTaxIds().isEmpty()) {
            taxes = taxRepository.findAllById(request.getTaxIds());
        } else {
            taxes = taxRepository.findByActiveTrue();
        }

        // Determine Discount from coupon or discountId
        BigDecimal flatDiscount = BigDecimal.ZERO;
        BigDecimal percentageDiscount = BigDecimal.ZERO;

        if (request.getCouponCode() != null && !request.getCouponCode().isEmpty()) {
            Optional<Coupon> couponOpt = couponRepository.findByCode(request.getCouponCode());
            if (couponOpt.isPresent()) {
                Coupon coupon = couponOpt.get();
                if (coupon.getActive() && coupon.getExpiryDate().isAfter(LocalDate.now())) {
                    if (coupon.getAmount() != null) {
                        flatDiscount = coupon.getAmount();
                    } else if (coupon.getPercentage() != null) {
                        percentageDiscount = coupon.getPercentage();
                    }
                }
            }
        } else if (request.getDiscountId() != null) {
            Optional<Discount> discountOpt = discountRepository.findById(request.getDiscountId());
            if (discountOpt.isPresent()) {
                Discount discount = discountOpt.get();
                if (discount.getActive()) {
                    if (discount.getAmount() != null) {
                        flatDiscount = discount.getAmount();
                    } else if (discount.getPercentage() != null) {
                        percentageDiscount = discount.getPercentage();
                    }
                }
            }
        }

        BigDecimal baseTotal = BigDecimal.ZERO;
        List<ReservationDetail> details = new ArrayList<>();

        Reservation reservation = Reservation.builder()
                .customer(customer)
                .property(property)
                .status("CONFIRMED") // Default to CONFIRMED for active bookings
                .checkIn(request.getCheckIn())
                .checkOut(request.getCheckOut())
                .totalAmount(BigDecimal.ZERO) // Temporary
                .paidAmount(BigDecimal.ZERO)
                .build();

        for (Room room : rooms) {
            BigDecimal roomBase = room.getPrice().multiply(nightsMultiplier);
            baseTotal = baseTotal.add(roomBase);

            BigDecimal roomDiscount = BigDecimal.ZERO;
            if (flatDiscount.compareTo(BigDecimal.ZERO) > 0) {
                // Distribute flat discount across rooms
                roomDiscount = flatDiscount.divide(BigDecimal.valueOf(rooms.size()), 2, RoundingMode.HALF_UP);
            } else if (percentageDiscount.compareTo(BigDecimal.ZERO) > 0) {
                roomDiscount = roomBase.multiply(percentageDiscount).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            }

            BigDecimal roomSubtotal = roomBase.subtract(roomDiscount);
            if (roomSubtotal.compareTo(BigDecimal.ZERO) < 0) {
                roomSubtotal = BigDecimal.ZERO;
            }

            // Calculate taxes for this room
            BigDecimal roomTax = BigDecimal.ZERO;
            for (Tax tax : taxes) {
                BigDecimal taxValue = roomSubtotal.multiply(tax.getPercentage()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
                roomTax = roomTax.add(taxValue);
            }

            BigDecimal roomTotal = roomSubtotal.add(roomTax);

            details.add(ReservationDetail.builder()
                    .reservation(reservation)
                    .room(room)
                    .adults(request.getAdults())
                    .children(request.getChildren())
                    .price(room.getPrice())
                    .discount(roomDiscount)
                    .tax(roomTax)
                    .totalAmount(roomTotal)
                    .build());
        }

        BigDecimal grandTotal = details.stream()
                .map(ReservationDetail::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        reservation.setTotalAmount(grandTotal);
        reservation.setDetails(details);

        // Update room status to RESERVED
        rooms.forEach(room -> {
            room.setStatus("RESERVED");
            roomRepository.save(room);
        });

        Reservation savedReservation = reservationRepository.save(reservation);

        // Generate Invoice
        String invoiceNum = "INV-" + System.currentTimeMillis();
        BigDecimal totalTaxAmount = details.stream().map(ReservationDetail::getTax).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal totalDiscountAmount = details.stream().map(ReservationDetail::getDiscount).reduce(BigDecimal.ZERO, BigDecimal::add);

        Invoice invoice = Invoice.builder()
                .reservation(savedReservation)
                .invoiceNumber(invoiceNum)
                .dueDate(request.getCheckOut())
                .totalAmount(grandTotal)
                .taxAmount(totalTaxAmount)
                .discountAmount(totalDiscountAmount)
                .status("UNPAID")
                .build();
        invoiceRepository.save(invoice);

        return convertToResponse(savedReservation);
    }

    @Override
    public ReservationResponse getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
        return convertToResponse(reservation);
    }

    @Override
    public List<ReservationResponse> getAllReservations() {
        return reservationRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByCustomer(Long customerId) {
        return reservationRepository.findByCustomerId(customerId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ReservationResponse cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));

        if (reservation.getStatus().equals("CANCELLED") || reservation.getStatus().equals("CHECKED_OUT")) {
            throw new BadRequestException("Reservation cannot be cancelled in its current state: " + reservation.getStatus());
        }

        reservation.setStatus("CANCELLED");
        
        // Revert room status to AVAILABLE
        reservation.getDetails().forEach(detail -> {
            Room room = detail.getRoom();
            room.setStatus("AVAILABLE");
            roomRepository.save(room);
        });

        // Cancel Invoice
        invoiceRepository.findByReservationId(id).ifPresent(invoice -> {
            invoice.setStatus("CANCELLED");
            invoiceRepository.save(invoice);
        });

        Reservation updated = reservationRepository.save(reservation);
        return convertToResponse(updated);
    }

    @Override
    @Transactional
    public void checkIn(CheckInRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + request.getReservationId()));

        if (!reservation.getStatus().equals("CONFIRMED")) {
            throw new BadRequestException("Reservation must be CONFIRMED to check-in!");
        }

        Room assignedRoom = roomRepository.findById(request.getAssignedRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + request.getAssignedRoomId()));

        CheckIn checkIn = CheckIn.builder()
                .reservation(reservation)
                .documentUploaded(request.getDocumentUploaded())
                .assignedRoom(assignedRoom)
                .notes(request.getNotes())
                .build();
        checkInRepository.save(checkIn);

        reservation.setStatus("CHECKED_IN");
        assignedRoom.setStatus("OCCUPIED");
        roomRepository.save(assignedRoom);
        reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public void checkOut(CheckOutRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + request.getReservationId()));

        if (!reservation.getStatus().equals("CHECKED_IN")) {
            throw new BadRequestException("Stay must be CHECKED_IN to perform check-out!");
        }

        // Find associated check-in to retrieve room
        CheckIn checkIn = checkInRepository.findByReservationId(request.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Associated check-in record not found!"));

        BigDecimal finalCharges = reservation.getTotalAmount()
                .add(request.getDamageCharges())
                .add(request.getExtraCharges());

        CheckOut checkOut = CheckOut.builder()
                .reservation(reservation)
                .damageCharges(request.getDamageCharges())
                .extraCharges(request.getExtraCharges())
                .totalPaid(reservation.getPaidAmount())
                .notes(request.getNotes())
                .build();
        checkOutRepository.save(checkOut);

        reservation.setStatus("CHECKED_OUT");
        reservation.setTotalAmount(finalCharges); // Update final total with charges

        // Release room (set to CLEANING)
        Room room = checkIn.getAssignedRoom();
        room.setStatus("CLEANING");
        roomRepository.save(room);

        reservationRepository.save(reservation);

        // Update Invoice
        invoiceRepository.findByReservationId(reservation.getId()).ifPresent(invoice -> {
            invoice.setTotalAmount(finalCharges);
            if (reservation.getPaidAmount().compareTo(finalCharges) >= 0) {
                invoice.setStatus("PAID");
            } else if (reservation.getPaidAmount().compareTo(BigDecimal.ZERO) > 0) {
                invoice.setStatus("PARTIALLY_PAID");
            } else {
                invoice.setStatus("UNPAID");
            }
            invoiceRepository.save(invoice);
        });
    }

    @Override
    @Transactional
    public void recordPayment(PaymentRequest request) {
        Reservation reservation = reservationRepository.findById(request.getReservationId())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + request.getReservationId()));

        Payment payment = Payment.builder()
                .reservation(reservation)
                .paymentMethod(request.getPaymentMethod())
                .paymentStatus("COMPLETED")
                .amount(request.getAmount())
                .transactionId(request.getTransactionId())
                .build();
        paymentRepository.save(payment);

        reservation.setPaidAmount(reservation.getPaidAmount().add(request.getAmount()));
        reservationRepository.save(reservation);

        // Update Invoice Status
        invoiceRepository.findByReservationId(reservation.getId()).ifPresent(invoice -> {
            if (reservation.getPaidAmount().compareTo(invoice.getTotalAmount()) >= 0) {
                invoice.setStatus("PAID");
            } else if (reservation.getPaidAmount().compareTo(BigDecimal.ZERO) > 0) {
                invoice.setStatus("PARTIALLY_PAID");
            } else {
                invoice.setStatus("UNPAID");
            }
            invoiceRepository.save(invoice);
        });
    }

    private ReservationResponse convertToResponse(Reservation res) {
        long nights = ChronoUnit.DAYS.between(res.getCheckIn(), res.getCheckOut());
        List<RoomSelectionResponse> roomSelections = new ArrayList<>();

        if (res.getDetails() != null) {
            roomSelections = res.getDetails().stream().map(detail -> 
                RoomSelectionResponse.builder()
                        .roomId(detail.getRoom().getId())
                        .roomNumber(detail.getRoom().getRoomNumber())
                        .roomTypeName(detail.getRoom().getRoomType().getName())
                        .price(detail.getPrice())
                        .discount(detail.getDiscount())
                        .tax(detail.getTax())
                        .totalAmount(detail.getTotalAmount())
                        .build()
            ).collect(Collectors.toList());
        }

        return ReservationResponse.builder()
                .id(res.getId())
                .customerId(res.getCustomer().getId())
                .customerName(res.getCustomer().getFirstName() + " " + res.getCustomer().getLastName())
                .customerEmail(res.getCustomer().getEmail())
                .customerPhone(res.getCustomer().getPhone())
                .propertyId(res.getProperty().getId())
                .propertyName(res.getProperty().getName())
                .status(res.getStatus())
                .checkIn(res.getCheckIn())
                .checkOut(res.getCheckOut())
                .nights((int) nights)
                .totalAmount(res.getTotalAmount())
                .paidAmount(res.getPaidAmount())
                .rooms(roomSelections)
                .createdAt(res.getCreatedAt())
                .build();
    }
}
