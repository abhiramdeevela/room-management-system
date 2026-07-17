package com.homestay.reservation.controller;

import com.homestay.reservation.dto.MasterDataDto.RoomDto;
import com.homestay.reservation.service.RoomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<RoomDto>> getAllRooms() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<RoomDto> getRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }

    @GetMapping("/property/{propertyId}")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<RoomDto>> getRoomsByProperty(@PathVariable Long propertyId) {
        return ResponseEntity.ok(roomService.getRoomsByProperty(propertyId));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<RoomDto> createRoom(@Valid @RequestBody RoomDto roomDto) {
        return new ResponseEntity<>(roomService.createRoom(roomDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable Long id, @Valid @RequestBody RoomDto roomDto) {
        return ResponseEntity.ok(roomService.updateRoom(id, roomDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<RoomDto>> getAvailableRooms(
            @RequestParam Long propertyId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
        return ResponseEntity.ok(roomService.getAvailableRooms(propertyId, checkIn, checkOut));
    }

    @GetMapping("/available-globally")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<RoomDto>> getAvailableRoomsGlobally(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
        return ResponseEntity.ok(roomService.getAvailableRoomsGlobally(checkIn, checkOut));
    }
}
