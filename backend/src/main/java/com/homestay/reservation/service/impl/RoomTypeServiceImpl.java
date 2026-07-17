package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.MasterDataDto.RoomTypeDto;
import com.homestay.reservation.entity.RoomType;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.RoomTypeRepository;
import com.homestay.reservation.service.RoomTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoomTypeServiceImpl implements RoomTypeService {

    @Autowired
    private RoomTypeRepository roomTypeRepository;

    @Override
    public List<RoomTypeDto> getAllRoomTypes() {
        return roomTypeRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomTypeDto getRoomTypeById(Long id) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found with id: " + id));
        return convertToDto(roomType);
    }

    @Override
    @Transactional
    public RoomTypeDto createRoomType(RoomTypeDto roomTypeDto) {
        RoomType roomType = convertToEntity(roomTypeDto);
        RoomType saved = roomTypeRepository.save(roomType);
        return convertToDto(saved);
    }

    @Override
    @Transactional
    public RoomTypeDto updateRoomType(Long id, RoomTypeDto roomTypeDto) {
        RoomType roomType = roomTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found with id: " + id));

        roomType.setName(roomTypeDto.getName());
        roomType.setCapacity(roomTypeDto.getCapacity());
        roomType.setPrice(roomTypeDto.getPrice());
        roomType.setDescription(roomTypeDto.getDescription());

        RoomType updated = roomTypeRepository.save(roomType);
        return convertToDto(updated);
    }

    @Override
    @Transactional
    public void deleteRoomType(Long id) {
        if (!roomTypeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Room type not found with id: " + id);
        }
        roomTypeRepository.deleteById(id);
    }

    private RoomTypeDto convertToDto(RoomType roomType) {
        return RoomTypeDto.builder()
                .id(roomType.getId())
                .name(roomType.getName())
                .capacity(roomType.getCapacity())
                .price(roomType.getPrice())
                .description(roomType.getDescription())
                .build();
    }

    private RoomType convertToEntity(RoomTypeDto dto) {
        return RoomType.builder()
                .id(dto.getId())
                .name(dto.getName())
                .capacity(dto.getCapacity())
                .price(dto.getPrice())
                .description(dto.getDescription())
                .build();
    }
}
