package com.homestay.reservation.controller;

import com.homestay.reservation.dto.MasterDataDto.RoomTypeDto;
import com.homestay.reservation.service.RoomTypeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/room-types")
public class RoomTypeController {

    @Autowired
    private RoomTypeService roomTypeService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<RoomTypeDto>> getAllRoomTypes() {
        return ResponseEntity.ok(roomTypeService.getAllRoomTypes());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<RoomTypeDto> getRoomTypeById(@PathVariable Long id) {
        return ResponseEntity.ok(roomTypeService.getRoomTypeById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<RoomTypeDto> createRoomType(@Valid @RequestBody RoomTypeDto roomTypeDto) {
        return new ResponseEntity<>(roomTypeService.createRoomType(roomTypeDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<RoomTypeDto> updateRoomType(@PathVariable Long id, @Valid @RequestBody RoomTypeDto roomTypeDto) {
        return ResponseEntity.ok(roomTypeService.updateRoomType(id, roomTypeDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<Void> deleteRoomType(@PathVariable Long id) {
        roomTypeService.deleteRoomType(id);
        return ResponseEntity.noContent().build();
    }
}
