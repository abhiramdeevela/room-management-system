package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.MasterDataDto.RoomDto;
import com.homestay.reservation.entity.Amenity;
import com.homestay.reservation.entity.Property;
import com.homestay.reservation.entity.Room;
import com.homestay.reservation.entity.RoomType;
import com.homestay.reservation.exception.BadRequestException;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.AmenityRepository;
import com.homestay.reservation.repository.PropertyRepository;
import com.homestay.reservation.repository.RoomRepository;
import com.homestay.reservation.repository.RoomTypeRepository;
import com.homestay.reservation.service.RoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private PropertyRepository propertyRepository;

    @Autowired
    private RoomTypeRepository roomTypeRepository;

    @Autowired
    private AmenityRepository amenityRepository;

    @Override
    public List<RoomDto> getAllRooms() {
        return roomRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomDto> getRoomsByProperty(Long propertyId) {
        return roomRepository.findByPropertyId(propertyId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));
        return convertToDto(room);
    }

    @Override
    @Transactional
    public RoomDto createRoom(RoomDto roomDto) {
        Property property = propertyRepository.findById(roomDto.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + roomDto.getPropertyId()));

        RoomType roomType = roomTypeRepository.findById(roomDto.getRoomTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found with id: " + roomDto.getRoomTypeId()));

        if (roomRepository.existsByPropertyIdAndRoomNumber(roomDto.getPropertyId(), roomDto.getRoomNumber())) {
            throw new BadRequestException("Room number " + roomDto.getRoomNumber() + " already exists in this property!");
        }

        Room room = convertToEntity(roomDto, property, roomType);
        Room saved = roomRepository.save(room);
        return convertToDto(saved);
    }

    @Override
    @Transactional
    public RoomDto updateRoom(Long id, RoomDto roomDto) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + id));

        Property property = propertyRepository.findById(roomDto.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + roomDto.getPropertyId()));

        RoomType roomType = roomTypeRepository.findById(roomDto.getRoomTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Room type not found with id: " + roomDto.getRoomTypeId()));

        // If room number changes, check unique constraint
        if (!room.getRoomNumber().equals(roomDto.getRoomNumber()) &&
                roomRepository.existsByPropertyIdAndRoomNumber(roomDto.getPropertyId(), roomDto.getRoomNumber())) {
            throw new BadRequestException("Room number " + roomDto.getRoomNumber() + " already exists in this property!");
        }

        room.setRoomNumber(roomDto.getRoomNumber());
        room.setProperty(property);
        room.setRoomType(roomType);
        room.setFloor(roomDto.getFloor());
        room.setCapacity(roomDto.getCapacity());
        room.setPrice(roomDto.getPrice());
        if (roomDto.getStatus() != null) {
            room.setStatus(roomDto.getStatus());
        }
        room.setImages(roomDto.getImages());

        // Update Amenities
        if (roomDto.getAmenityIds() != null) {
            List<Amenity> amenities = amenityRepository.findAllById(roomDto.getAmenityIds());
            room.setAmenities(new HashSet<>(amenities));
        }

        Room updated = roomRepository.save(room);
        return convertToDto(updated);
    }

    @Override
    @Transactional
    public void deleteRoom(Long id) {
        if (!roomRepository.existsById(id)) {
            throw new ResourceNotFoundException("Room not found with id: " + id);
        }
        roomRepository.deleteById(id);
    }

    @Override
    public List<RoomDto> getAvailableRooms(Long propertyId, LocalDate checkIn, LocalDate checkOut) {
        if (checkIn.isAfter(checkOut) || checkIn.isEqual(checkOut)) {
            throw new BadRequestException("Check-in date must be before check-out date!");
        }
        return roomRepository.findAvailableRooms(propertyId, checkIn, checkOut).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<RoomDto> getAvailableRoomsGlobally(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn.isAfter(checkOut) || checkIn.isEqual(checkOut)) {
            throw new BadRequestException("Check-in date must be before check-out date!");
        }
        return roomRepository.findAvailableRoomsGlobally(checkIn, checkOut).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private RoomDto convertToDto(Room room) {
        Set<Long> amenityIds = new HashSet<>();
        Set<String> amenityNames = new HashSet<>();

        if (room.getAmenities() != null) {
            room.getAmenities().forEach(amenity -> {
                amenityIds.add(amenity.getId());
                amenityNames.add(amenity.getName());
            });
        }

        return RoomDto.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .propertyId(room.getProperty().getId())
                .propertyName(room.getProperty().getName())
                .roomTypeId(room.getRoomType().getId())
                .roomTypeName(room.getRoomType().getName())
                .floor(room.getFloor())
                .capacity(room.getCapacity())
                .price(room.getPrice())
                .status(room.getStatus())
                .images(room.getImages())
                .amenityIds(amenityIds)
                .amenityNames(amenityNames)
                .build();
    }

    private Room convertToEntity(RoomDto dto, Property property, RoomType roomType) {
        Set<Amenity> amenities = new HashSet<>();
        if (dto.getAmenityIds() != null && !dto.getAmenityIds().isEmpty()) {
            amenities.addAll(amenityRepository.findAllById(dto.getAmenityIds()));
        }

        return Room.builder()
                .id(dto.getId())
                .roomNumber(dto.getRoomNumber())
                .property(property)
                .roomType(roomType)
                .floor(dto.getFloor())
                .capacity(dto.getCapacity())
                .price(dto.getPrice())
                .status(dto.getStatus() == null ? "AVAILABLE" : dto.getStatus())
                .images(dto.getImages())
                .amenities(amenities)
                .build();
    }
}
