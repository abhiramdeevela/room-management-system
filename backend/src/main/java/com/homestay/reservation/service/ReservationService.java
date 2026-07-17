package com.homestay.reservation.service;

import com.homestay.reservation.dto.TransactionDto.*;
import java.util.List;

public interface ReservationService {
    ReservationResponse bookRoom(ReservationRequest request);
    ReservationResponse getReservationById(Long id);
    List<ReservationResponse> getAllReservations();
    List<ReservationResponse> getReservationsByCustomer(Long customerId);
    ReservationResponse cancelReservation(Long id);
    void checkIn(CheckInRequest request);
    void checkOut(CheckOutRequest request);
    void recordPayment(PaymentRequest request);
}
