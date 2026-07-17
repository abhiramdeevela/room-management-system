package com.homestay.reservation.service;

import com.homestay.reservation.dto.MasterDataDto.RoomDto;
import java.time.LocalDate;
import java.util.List;

public interface RoomService {
    List<RoomDto> getAllRooms();
    List<RoomDto> getRoomsByProperty(Long propertyId);
    RoomDto getRoomById(Long id);
    RoomDto createRoom(RoomDto roomDto);
    RoomDto updateRoom(Long id, RoomDto roomDto);
    void deleteRoom(Long id);
    List<RoomDto> getAvailableRooms(Long propertyId, LocalDate checkIn, LocalDate checkOut);
    List<RoomDto> getAvailableRoomsGlobally(LocalDate checkIn, LocalDate checkOut);
}
