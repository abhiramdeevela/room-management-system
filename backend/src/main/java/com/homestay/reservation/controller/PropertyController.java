package com.homestay.reservation.controller;

import com.homestay.reservation.dto.MasterDataDto.PropertyDto;
import com.homestay.reservation.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    @Autowired
    private PropertyService propertyService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('PERM_PROPERTIES_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<List<PropertyDto>> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('PERM_PROPERTIES_READ', 'ROLE_CUSTOMER')")
    public ResponseEntity<PropertyDto> getPropertyById(@PathVariable Long id) {
        return ResponseEntity.ok(propertyService.getPropertyById(id));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PERM_PROPERTIES_WRITE')")
    public ResponseEntity<PropertyDto> createProperty(@Valid @RequestBody PropertyDto propertyDto) {
        return new ResponseEntity<>(propertyService.createProperty(propertyDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_PROPERTIES_WRITE')")
    public ResponseEntity<PropertyDto> updateProperty(@PathVariable Long id, @Valid @RequestBody PropertyDto propertyDto) {
        return ResponseEntity.ok(propertyService.updateProperty(id, propertyDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_PROPERTIES_WRITE')")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }
}
