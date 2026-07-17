package com.homestay.reservation.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class TransactionDto {

    public static class CustomerDto {

        private Long id;

        @NotBlank(message = "First name is required")
        private String firstName;

        @NotBlank(message = "Last name is required")
        private String lastName;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        @NotBlank(message = "Phone number is required")
        private String phone;

        private String address;

        @NotBlank(message = "Government ID is required")
        private String governmentId;

        private String emergencyContact;
        private Long userId;
        public CustomerDto() {}

        public CustomerDto(Long id, String firstName, String lastName, String email, String phone, String address, String governmentId, String emergencyContact, Long userId) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.phone = phone;
            this.address = address;
            this.governmentId = governmentId;
            this.emergencyContact = emergencyContact;
            this.userId = userId;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getFirstName() {
            return this.firstName;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public String getLastName() {
            return this.lastName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public String getEmail() {
            return this.email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPhone() {
            return this.phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getAddress() {
            return this.address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getGovernmentId() {
            return this.governmentId;
        }

        public void setGovernmentId(String governmentId) {
            this.governmentId = governmentId;
        }

        public String getEmergencyContact() {
            return this.emergencyContact;
        }

        public void setEmergencyContact(String emergencyContact) {
            this.emergencyContact = emergencyContact;
        }

        public Long getUserId() {
            return this.userId;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public static CustomerDtoBuilder builder() {
            return new CustomerDtoBuilder();
        }

        public static class CustomerDtoBuilder {
            private Long id;
            private String firstName;
            private String lastName;
            private String email;
            private String phone;
            private String address;
            private String governmentId;
            private String emergencyContact;
            private Long userId;

            public CustomerDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public CustomerDtoBuilder firstName(String firstName) {
                this.firstName = firstName;
                return this;
            }

            public CustomerDtoBuilder lastName(String lastName) {
                this.lastName = lastName;
                return this;
            }

            public CustomerDtoBuilder email(String email) {
                this.email = email;
                return this;
            }

            public CustomerDtoBuilder phone(String phone) {
                this.phone = phone;
                return this;
            }

            public CustomerDtoBuilder address(String address) {
                this.address = address;
                return this;
            }

            public CustomerDtoBuilder governmentId(String governmentId) {
                this.governmentId = governmentId;
                return this;
            }

            public CustomerDtoBuilder emergencyContact(String emergencyContact) {
                this.emergencyContact = emergencyContact;
                return this;
            }

            public CustomerDtoBuilder userId(Long userId) {
                this.userId = userId;
                return this;
            }

            public CustomerDto build() {
                return new CustomerDto(this.id, this.firstName, this.lastName, this.email, this.phone, this.address, this.governmentId, this.emergencyContact, this.userId);
                }
        }

    }

    public static class ReservationRequest {

        @NotNull(message = "Customer ID is required")
        private Long customerId;

        @NotNull(message = "Property ID is required")
        private Long propertyId;

        @NotEmpty(message = "At least one room must be selected")
        private List<Long> roomIds;

        @NotNull(message = "Number of adults is required")
        @Min(value = 1, message = "At least 1 adult is required")
        private Integer adults;

        private Integer children = 0;

        @NotNull(message = "Check-in date is required")
        private LocalDate checkIn;

        @NotNull(message = "Check-out date is required")
        private LocalDate checkOut;

        private String couponCode;
        private Long discountId;
        private List<Long> taxIds;
        public ReservationRequest() {}

        public ReservationRequest(Long customerId, Long propertyId, List<Long> roomIds, Integer adults, Integer children, LocalDate checkIn, LocalDate checkOut, String couponCode, Long discountId, List<Long> taxIds) {
            this.customerId = customerId;
            this.propertyId = propertyId;
            this.roomIds = roomIds;
            this.adults = adults;
            this.children = children;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            this.couponCode = couponCode;
            this.discountId = discountId;
            this.taxIds = taxIds;
        }

        public Long getCustomerId() {
            return this.customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public Long getPropertyId() {
            return this.propertyId;
        }

        public void setPropertyId(Long propertyId) {
            this.propertyId = propertyId;
        }

        public List<Long> getRoomIds() {
            return this.roomIds;
        }

        public void setRoomIds(List<Long> roomIds) {
            this.roomIds = roomIds;
        }

        public Integer getAdults() {
            return this.adults;
        }

        public void setAdults(Integer adults) {
            this.adults = adults;
        }

        public Integer getChildren() {
            return this.children;
        }

        public void setChildren(Integer children) {
            this.children = children;
        }

        public LocalDate getCheckIn() {
            return this.checkIn;
        }

        public void setCheckIn(LocalDate checkIn) {
            this.checkIn = checkIn;
        }

        public LocalDate getCheckOut() {
            return this.checkOut;
        }

        public void setCheckOut(LocalDate checkOut) {
            this.checkOut = checkOut;
        }

        public String getCouponCode() {
            return this.couponCode;
        }

        public void setCouponCode(String couponCode) {
            this.couponCode = couponCode;
        }

        public Long getDiscountId() {
            return this.discountId;
        }

        public void setDiscountId(Long discountId) {
            this.discountId = discountId;
        }

        public List<Long> getTaxIds() {
            return this.taxIds;
        }

        public void setTaxIds(List<Long> taxIds) {
            this.taxIds = taxIds;
        }

        public static ReservationRequestBuilder builder() {
            return new ReservationRequestBuilder();
        }

        public static class ReservationRequestBuilder {
            private Long customerId;
            private Long propertyId;
            private List<Long> roomIds;
            private Integer adults;
            private Integer children;
            private LocalDate checkIn;
            private LocalDate checkOut;
            private String couponCode;
            private Long discountId;
            private List<Long> taxIds;

            public ReservationRequestBuilder customerId(Long customerId) {
                this.customerId = customerId;
                return this;
            }

            public ReservationRequestBuilder propertyId(Long propertyId) {
                this.propertyId = propertyId;
                return this;
            }

            public ReservationRequestBuilder roomIds(List<Long> roomIds) {
                this.roomIds = roomIds;
                return this;
            }

            public ReservationRequestBuilder adults(Integer adults) {
                this.adults = adults;
                return this;
            }

            public ReservationRequestBuilder children(Integer children) {
                this.children = children;
                return this;
            }

            public ReservationRequestBuilder checkIn(LocalDate checkIn) {
                this.checkIn = checkIn;
                return this;
            }

            public ReservationRequestBuilder checkOut(LocalDate checkOut) {
                this.checkOut = checkOut;
                return this;
            }

            public ReservationRequestBuilder couponCode(String couponCode) {
                this.couponCode = couponCode;
                return this;
            }

            public ReservationRequestBuilder discountId(Long discountId) {
                this.discountId = discountId;
                return this;
            }

            public ReservationRequestBuilder taxIds(List<Long> taxIds) {
                this.taxIds = taxIds;
                return this;
            }

            public ReservationRequest build() {
                return new ReservationRequest(this.customerId, this.propertyId, this.roomIds, this.adults, this.children, this.checkIn, this.checkOut, this.couponCode, this.discountId, this.taxIds);
                }
        }

    }

    public static class ReservationResponse {

        private Long id;
        private Long customerId;
        private String customerName;
        private String customerEmail;
        private String customerPhone;
        private Long propertyId;
        private String propertyName;
        private String status;
        private LocalDate checkIn;
        private LocalDate checkOut;
        private Integer nights;
        private BigDecimal totalAmount;
        private BigDecimal paidAmount;
        private List<RoomSelectionResponse> rooms;
        private LocalDateTime createdAt;
        public ReservationResponse() {}

        public ReservationResponse(Long id, Long customerId, String customerName, String customerEmail, String customerPhone, Long propertyId, String propertyName, String status, LocalDate checkIn, LocalDate checkOut, Integer nights, BigDecimal totalAmount, BigDecimal paidAmount, List<RoomSelectionResponse> rooms, LocalDateTime createdAt) {
            this.id = id;
            this.customerId = customerId;
            this.customerName = customerName;
            this.customerEmail = customerEmail;
            this.customerPhone = customerPhone;
            this.propertyId = propertyId;
            this.propertyName = propertyName;
            this.status = status;
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            this.nights = nights;
            this.totalAmount = totalAmount;
            this.paidAmount = paidAmount;
            this.rooms = rooms;
            this.createdAt = createdAt;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getCustomerId() {
            return this.customerId;
        }

        public void setCustomerId(Long customerId) {
            this.customerId = customerId;
        }

        public String getCustomerName() {
            return this.customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getCustomerEmail() {
            return this.customerEmail;
        }

        public void setCustomerEmail(String customerEmail) {
            this.customerEmail = customerEmail;
        }

        public String getCustomerPhone() {
            return this.customerPhone;
        }

        public void setCustomerPhone(String customerPhone) {
            this.customerPhone = customerPhone;
        }

        public Long getPropertyId() {
            return this.propertyId;
        }

        public void setPropertyId(Long propertyId) {
            this.propertyId = propertyId;
        }

        public String getPropertyName() {
            return this.propertyName;
        }

        public void setPropertyName(String propertyName) {
            this.propertyName = propertyName;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public LocalDate getCheckIn() {
            return this.checkIn;
        }

        public void setCheckIn(LocalDate checkIn) {
            this.checkIn = checkIn;
        }

        public LocalDate getCheckOut() {
            return this.checkOut;
        }

        public void setCheckOut(LocalDate checkOut) {
            this.checkOut = checkOut;
        }

        public Integer getNights() {
            return this.nights;
        }

        public void setNights(Integer nights) {
            this.nights = nights;
        }

        public BigDecimal getTotalAmount() {
            return this.totalAmount;
        }

        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }

        public BigDecimal getPaidAmount() {
            return this.paidAmount;
        }

        public void setPaidAmount(BigDecimal paidAmount) {
            this.paidAmount = paidAmount;
        }

        public List<RoomSelectionResponse> getRooms() {
            return this.rooms;
        }

        public void setRooms(List<RoomSelectionResponse> rooms) {
            this.rooms = rooms;
        }

        public LocalDateTime getCreatedAt() {
            return this.createdAt;
        }

        public void setCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
        }

        public static ReservationResponseBuilder builder() {
            return new ReservationResponseBuilder();
        }

        public static class ReservationResponseBuilder {
            private Long id;
            private Long customerId;
            private String customerName;
            private String customerEmail;
            private String customerPhone;
            private Long propertyId;
            private String propertyName;
            private String status;
            private LocalDate checkIn;
            private LocalDate checkOut;
            private Integer nights;
            private BigDecimal totalAmount;
            private BigDecimal paidAmount;
            private List<RoomSelectionResponse> rooms;
            private LocalDateTime createdAt;

            public ReservationResponseBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public ReservationResponseBuilder customerId(Long customerId) {
                this.customerId = customerId;
                return this;
            }

            public ReservationResponseBuilder customerName(String customerName) {
                this.customerName = customerName;
                return this;
            }

            public ReservationResponseBuilder customerEmail(String customerEmail) {
                this.customerEmail = customerEmail;
                return this;
            }

            public ReservationResponseBuilder customerPhone(String customerPhone) {
                this.customerPhone = customerPhone;
                return this;
            }

            public ReservationResponseBuilder propertyId(Long propertyId) {
                this.propertyId = propertyId;
                return this;
            }

            public ReservationResponseBuilder propertyName(String propertyName) {
                this.propertyName = propertyName;
                return this;
            }

            public ReservationResponseBuilder status(String status) {
                this.status = status;
                return this;
            }

            public ReservationResponseBuilder checkIn(LocalDate checkIn) {
                this.checkIn = checkIn;
                return this;
            }

            public ReservationResponseBuilder checkOut(LocalDate checkOut) {
                this.checkOut = checkOut;
                return this;
            }

            public ReservationResponseBuilder nights(Integer nights) {
                this.nights = nights;
                return this;
            }

            public ReservationResponseBuilder totalAmount(BigDecimal totalAmount) {
                this.totalAmount = totalAmount;
                return this;
            }

            public ReservationResponseBuilder paidAmount(BigDecimal paidAmount) {
                this.paidAmount = paidAmount;
                return this;
            }

            public ReservationResponseBuilder rooms(List<RoomSelectionResponse> rooms) {
                this.rooms = rooms;
                return this;
            }

            public ReservationResponseBuilder createdAt(LocalDateTime createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            public ReservationResponse build() {
                return new ReservationResponse(this.id, this.customerId, this.customerName, this.customerEmail, this.customerPhone, this.propertyId, this.propertyName, this.status, this.checkIn, this.checkOut, this.nights, this.totalAmount, this.paidAmount, this.rooms, this.createdAt);
                }
        }

    }

    public static class RoomSelectionResponse {

        private Long roomId;
        private String roomNumber;
        private String roomTypeName;
        private BigDecimal price;
        private BigDecimal discount;
        private BigDecimal tax;
        private BigDecimal totalAmount;
        public RoomSelectionResponse() {}

        public RoomSelectionResponse(Long roomId, String roomNumber, String roomTypeName, BigDecimal price, BigDecimal discount, BigDecimal tax, BigDecimal totalAmount) {
            this.roomId = roomId;
            this.roomNumber = roomNumber;
            this.roomTypeName = roomTypeName;
            this.price = price;
            this.discount = discount;
            this.tax = tax;
            this.totalAmount = totalAmount;
        }

        public Long getRoomId() {
            return this.roomId;
        }

        public void setRoomId(Long roomId) {
            this.roomId = roomId;
        }

        public String getRoomNumber() {
            return this.roomNumber;
        }

        public void setRoomNumber(String roomNumber) {
            this.roomNumber = roomNumber;
        }

        public String getRoomTypeName() {
            return this.roomTypeName;
        }

        public void setRoomTypeName(String roomTypeName) {
            this.roomTypeName = roomTypeName;
        }

        public BigDecimal getPrice() {
            return this.price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public BigDecimal getDiscount() {
            return this.discount;
        }

        public void setDiscount(BigDecimal discount) {
            this.discount = discount;
        }

        public BigDecimal getTax() {
            return this.tax;
        }

        public void setTax(BigDecimal tax) {
            this.tax = tax;
        }

        public BigDecimal getTotalAmount() {
            return this.totalAmount;
        }

        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }

        public static RoomSelectionResponseBuilder builder() {
            return new RoomSelectionResponseBuilder();
        }

        public static class RoomSelectionResponseBuilder {
            private Long roomId;
            private String roomNumber;
            private String roomTypeName;
            private BigDecimal price;
            private BigDecimal discount;
            private BigDecimal tax;
            private BigDecimal totalAmount;

            public RoomSelectionResponseBuilder roomId(Long roomId) {
                this.roomId = roomId;
                return this;
            }

            public RoomSelectionResponseBuilder roomNumber(String roomNumber) {
                this.roomNumber = roomNumber;
                return this;
            }

            public RoomSelectionResponseBuilder roomTypeName(String roomTypeName) {
                this.roomTypeName = roomTypeName;
                return this;
            }

            public RoomSelectionResponseBuilder price(BigDecimal price) {
                this.price = price;
                return this;
            }

            public RoomSelectionResponseBuilder discount(BigDecimal discount) {
                this.discount = discount;
                return this;
            }

            public RoomSelectionResponseBuilder tax(BigDecimal tax) {
                this.tax = tax;
                return this;
            }

            public RoomSelectionResponseBuilder totalAmount(BigDecimal totalAmount) {
                this.totalAmount = totalAmount;
                return this;
            }

            public RoomSelectionResponse build() {
                return new RoomSelectionResponse(this.roomId, this.roomNumber, this.roomTypeName, this.price, this.discount, this.tax, this.totalAmount);
                }
        }

    }

    public static class CheckInRequest {

        @NotNull(message = "Reservation ID is required")
        private Long reservationId;

        @NotNull(message = "Assigned Room ID is required")
        private Long assignedRoomId;

        private String documentUploaded; // Base64 or URL
        private String notes;
        public CheckInRequest() {}

        public CheckInRequest(Long reservationId, Long assignedRoomId, String documentUploaded, String notes) {
            this.reservationId = reservationId;
            this.assignedRoomId = assignedRoomId;
            this.documentUploaded = documentUploaded;
            this.notes = notes;
        }

        public Long getReservationId() {
            return this.reservationId;
        }

        public void setReservationId(Long reservationId) {
            this.reservationId = reservationId;
        }

        public Long getAssignedRoomId() {
            return this.assignedRoomId;
        }

        public void setAssignedRoomId(Long assignedRoomId) {
            this.assignedRoomId = assignedRoomId;
        }

        public String getDocumentUploaded() {
            return this.documentUploaded;
        }

        public void setDocumentUploaded(String documentUploaded) {
            this.documentUploaded = documentUploaded;
        }

        public String getNotes() {
            return this.notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

    }

    public static class CheckOutRequest {

        @NotNull(message = "Reservation ID is required")
        private Long reservationId;

        private BigDecimal damageCharges = BigDecimal.ZERO;
        private BigDecimal extraCharges = BigDecimal.ZERO;
        private String notes;
        public CheckOutRequest() {}

        public CheckOutRequest(Long reservationId, BigDecimal damageCharges, BigDecimal extraCharges, String notes) {
            this.reservationId = reservationId;
            this.damageCharges = damageCharges;
            this.extraCharges = extraCharges;
            this.notes = notes;
        }

        public Long getReservationId() {
            return this.reservationId;
        }

        public void setReservationId(Long reservationId) {
            this.reservationId = reservationId;
        }

        public BigDecimal getDamageCharges() {
            return this.damageCharges;
        }

        public void setDamageCharges(BigDecimal damageCharges) {
            this.damageCharges = damageCharges;
        }

        public BigDecimal getExtraCharges() {
            return this.extraCharges;
        }

        public void setExtraCharges(BigDecimal extraCharges) {
            this.extraCharges = extraCharges;
        }

        public String getNotes() {
            return this.notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

    }

    public static class PaymentRequest {

        @NotNull(message = "Reservation ID is required")
        private Long reservationId;

        @NotBlank(message = "Payment method is required")
        private String paymentMethod; // CASH, CREDIT_CARD, DEBIT_CARD, UPI, BANK_TRANSFER

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be positive")
        private BigDecimal amount;

        private String transactionId;
        public PaymentRequest() {}

        public PaymentRequest(Long reservationId, String paymentMethod, BigDecimal amount, String transactionId) {
            this.reservationId = reservationId;
            this.paymentMethod = paymentMethod;
            this.amount = amount;
            this.transactionId = transactionId;
        }

        public Long getReservationId() {
            return this.reservationId;
        }

        public void setReservationId(Long reservationId) {
            this.reservationId = reservationId;
        }

        public String getPaymentMethod() {
            return this.paymentMethod;
        }

        public void setPaymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public BigDecimal getAmount() {
            return this.amount;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }

        public String getTransactionId() {
            return this.transactionId;
        }

        public void setTransactionId(String transactionId) {
            this.transactionId = transactionId;
        }

    }

    public static class InvoiceDto {

        private Long id;
        private Long reservationId;
        private String invoiceNumber;
        private LocalDateTime issueDate;
        private LocalDate dueDate;
        private BigDecimal totalAmount;
        private BigDecimal taxAmount;
        private BigDecimal discountAmount;
        private String status; // PAID, UNPAID, PARTIALLY_PAID
        public InvoiceDto() {}

        public InvoiceDto(Long id, Long reservationId, String invoiceNumber, LocalDateTime issueDate, LocalDate dueDate, BigDecimal totalAmount, BigDecimal taxAmount, BigDecimal discountAmount, String status) {
            this.id = id;
            this.reservationId = reservationId;
            this.invoiceNumber = invoiceNumber;
            this.issueDate = issueDate;
            this.dueDate = dueDate;
            this.totalAmount = totalAmount;
            this.taxAmount = taxAmount;
            this.discountAmount = discountAmount;
            this.status = status;
        }

        public Long getId() {
            return this.id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getReservationId() {
            return this.reservationId;
        }

        public void setReservationId(Long reservationId) {
            this.reservationId = reservationId;
        }

        public String getInvoiceNumber() {
            return this.invoiceNumber;
        }

        public void setInvoiceNumber(String invoiceNumber) {
            this.invoiceNumber = invoiceNumber;
        }

        public LocalDateTime getIssueDate() {
            return this.issueDate;
        }

        public void setIssueDate(LocalDateTime issueDate) {
            this.issueDate = issueDate;
        }

        public LocalDate getDueDate() {
            return this.dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public BigDecimal getTotalAmount() {
            return this.totalAmount;
        }

        public void setTotalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
        }

        public BigDecimal getTaxAmount() {
            return this.taxAmount;
        }

        public void setTaxAmount(BigDecimal taxAmount) {
            this.taxAmount = taxAmount;
        }

        public BigDecimal getDiscountAmount() {
            return this.discountAmount;
        }

        public void setDiscountAmount(BigDecimal discountAmount) {
            this.discountAmount = discountAmount;
        }

        public String getStatus() {
            return this.status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public static InvoiceDtoBuilder builder() {
            return new InvoiceDtoBuilder();
        }

        public static class InvoiceDtoBuilder {
            private Long id;
            private Long reservationId;
            private String invoiceNumber;
            private LocalDateTime issueDate;
            private LocalDate dueDate;
            private BigDecimal totalAmount;
            private BigDecimal taxAmount;
            private BigDecimal discountAmount;
            private String status;

            public InvoiceDtoBuilder id(Long id) {
                this.id = id;
                return this;
            }

            public InvoiceDtoBuilder reservationId(Long reservationId) {
                this.reservationId = reservationId;
                return this;
            }

            public InvoiceDtoBuilder invoiceNumber(String invoiceNumber) {
                this.invoiceNumber = invoiceNumber;
                return this;
            }

            public InvoiceDtoBuilder issueDate(LocalDateTime issueDate) {
                this.issueDate = issueDate;
                return this;
            }

            public InvoiceDtoBuilder dueDate(LocalDate dueDate) {
                this.dueDate = dueDate;
                return this;
            }

            public InvoiceDtoBuilder totalAmount(BigDecimal totalAmount) {
                this.totalAmount = totalAmount;
                return this;
            }

            public InvoiceDtoBuilder taxAmount(BigDecimal taxAmount) {
                this.taxAmount = taxAmount;
                return this;
            }

            public InvoiceDtoBuilder discountAmount(BigDecimal discountAmount) {
                this.discountAmount = discountAmount;
                return this;
            }

            public InvoiceDtoBuilder status(String status) {
                this.status = status;
                return this;
            }

            public InvoiceDto build() {
                return new InvoiceDto(this.id, this.reservationId, this.invoiceNumber, this.issueDate, this.dueDate, this.totalAmount, this.taxAmount, this.discountAmount, this.status);
                }
        }

    }
}
