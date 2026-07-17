package com.homestay.reservation.repository;

import com.homestay.reservation.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByPropertyId(Long propertyId);
    boolean existsByPropertyIdAndRoomNumber(Long propertyId, String roomNumber);

    @Query("SELECT r FROM Room r WHERE r.property.id = :propertyId AND r.id NOT IN (" +
           "  SELECT rd.room.id FROM ReservationDetail rd JOIN rd.reservation res " +
           "  WHERE res.property.id = :propertyId " +
           "  AND res.status IN ('CONFIRMED', 'CHECKED_IN') " +
           "  AND res.checkIn < :checkOut " +
           "  AND res.checkOut > :checkIn" +
           ")")
    List<Room> findAvailableRooms(
        @Param("propertyId") Long propertyId, 
        @Param("checkIn") LocalDate checkIn, 
        @Param("checkOut") LocalDate checkOut
    );

    @Query("SELECT r FROM Room r WHERE r.id NOT IN (" +
           "  SELECT rd.room.id FROM ReservationDetail rd JOIN rd.reservation res " +
           "  WHERE res.status IN ('CONFIRMED', 'CHECKED_IN') " +
           "  AND res.checkIn < :checkOut " +
           "  AND res.checkOut > :checkIn" +
           ")")
    List<Room> findAvailableRoomsGlobally(
        @Param("checkIn") LocalDate checkIn, 
        @Param("checkOut") LocalDate checkOut
    );
}
