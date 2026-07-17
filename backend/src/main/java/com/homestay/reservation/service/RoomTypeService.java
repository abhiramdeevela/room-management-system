package com.homestay.reservation.service;

import com.homestay.reservation.dto.MasterDataDto.RoomTypeDto;
import java.util.List;

public interface RoomTypeService {
    List<RoomTypeDto> getAllRoomTypes();
    RoomTypeDto getRoomTypeById(Long id);
    RoomTypeDto createRoomType(RoomTypeDto roomTypeDto);
    RoomTypeDto updateRoomType(Long id, RoomTypeDto roomTypeDto);
    void deleteRoomType(Long id);
}
