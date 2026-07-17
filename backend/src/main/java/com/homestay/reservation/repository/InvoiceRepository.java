package com.homestay.reservation.repository;

import com.homestay.reservation.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    Optional<Invoice> findByReservationId(Long reservationId);
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
}
