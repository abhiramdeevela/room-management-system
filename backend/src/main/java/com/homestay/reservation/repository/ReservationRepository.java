package com.homestay.reservation.repository;

import com.homestay.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByCustomerId(Long customerId);
    List<Reservation> findByPropertyId(Long propertyId);
    @Query("SELECT r FROM Reservation r WHERE r.checkIn = :checkIn")
    List<Reservation> findByCheckIn(@Param("checkIn") LocalDate checkIn);
    List<Reservation> findByCheckOut(LocalDate checkOut);
    List<Reservation> findByStatus(String status);
    
    @Query("SELECT r FROM Reservation r WHERE r.checkIn = :date AND r.status = 'CONFIRMED'")
    List<Reservation> findTodaysCheckIns(@Param("date") LocalDate date);

    @Query("SELECT r FROM Reservation r WHERE r.checkOut = :date AND r.status = 'CHECKED_IN'")
    List<Reservation> findTodaysCheckOuts(@Param("date") LocalDate date);

    @Query("SELECT r FROM Reservation r WHERE r.status = 'CHECKED_IN'")
    List<Reservation> findCurrentOccupiedStays();

    @Query("SELECT r FROM Reservation r WHERE r.status = 'CONFIRMED' AND r.checkIn <= :date AND r.checkOut >= :date")
    List<Reservation> findCurrentReservedStays(@Param("date") LocalDate date);

    @Query("SELECT r FROM Reservation r WHERE r.createdAt >= :startDate")
    List<Reservation> findRecentReservations(@Param("startDate") java.time.LocalDateTime startDate);
}
