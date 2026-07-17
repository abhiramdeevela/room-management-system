package com.homestay.reservation.controller;

import com.homestay.reservation.dto.MasterDataDto.AmenityDto;
import com.homestay.reservation.service.AmenityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/amenities")
public class AmenityController {

    @Autowired
    private AmenityService amenityService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<AmenityDto>> getAllAmenities() {
        return ResponseEntity.ok(amenityService.getAllAmenities());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('PERM_ROOMS_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<AmenityDto> getAmenityById(@PathVariable Long id) {
        return ResponseEntity.ok(amenityService.getAmenityById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<AmenityDto> createAmenity(@Valid @RequestBody AmenityDto amenityDto) {
        return new ResponseEntity<>(amenityService.createAmenity(amenityDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<AmenityDto> updateAmenity(@PathVariable Long id, @Valid @RequestBody AmenityDto amenityDto) {
        return ResponseEntity.ok(amenityService.updateAmenity(id, amenityDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_ROOMS_WRITE')")
    public ResponseEntity<Void> deleteAmenity(@PathVariable Long id) {
        amenityService.deleteAmenity(id);
        return ResponseEntity.noContent().build();
    }
}
