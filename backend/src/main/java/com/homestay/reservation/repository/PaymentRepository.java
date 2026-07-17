package com.homestay.reservation.repository;

import com.homestay.reservation.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByReservationId(Long reservationId);

    @Query("SELECT p FROM Payment p WHERE p.paymentDate >= :startDate")
    List<Payment> findRecentPayments(@Param("startDate") LocalDateTime startDate);
}
