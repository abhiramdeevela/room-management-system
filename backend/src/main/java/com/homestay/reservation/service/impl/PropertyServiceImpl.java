package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.MasterDataDto.PropertyDto;
import com.homestay.reservation.entity.Property;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.PropertyRepository;
import com.homestay.reservation.service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PropertyServiceImpl implements PropertyService {

    @Autowired
    private PropertyRepository propertyRepository;

    @Override
    public List<PropertyDto> getAllProperties() {
        return propertyRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public PropertyDto getPropertyById(Long id) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));
        return convertToDto(property);
    }

    @Override
    @Transactional
    public PropertyDto createProperty(PropertyDto propertyDto) {
        Property property = convertToEntity(propertyDto);
        Property saved = propertyRepository.save(property);
        return convertToDto(saved);
    }

    @Override
    @Transactional
    public PropertyDto updateProperty(Long id, PropertyDto propertyDto) {
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found with id: " + id));

        property.setName(propertyDto.getName());
        property.setOwnerName(propertyDto.getOwnerName());
        property.setAddress(propertyDto.getAddress());
        property.setContactNumber(propertyDto.getContactNumber());
        property.setEmail(propertyDto.getEmail());
        property.setDescription(propertyDto.getDescription());
        property.setLocation(propertyDto.getLocation());
        if (propertyDto.getStatus() != null) {
            property.setStatus(propertyDto.getStatus());
        }
        property.setImages(propertyDto.getImages());

        Property updated = propertyRepository.save(property);
        return convertToDto(updated);
    }

    @Override
    @Transactional
    public void deleteProperty(Long id) {
        if (!propertyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Property not found with id: " + id);
        }
        propertyRepository.deleteById(id);
    }

    private PropertyDto convertToDto(Property property) {
        return PropertyDto.builder()
                .id(property.getId())
                .name(property.getName())
                .ownerName(property.getOwnerName())
                .address(property.getAddress())
                .contactNumber(property.getContactNumber())
                .email(property.getEmail())
                .description(property.getDescription())
                .location(property.getLocation())
                .status(property.getStatus())
                .images(property.getImages())
                .build();
    }

    private Property convertToEntity(PropertyDto dto) {
        return Property.builder()
                .id(dto.getId())
                .name(dto.getName())
                .ownerName(dto.getOwnerName())
                .address(dto.getAddress())
                .contactNumber(dto.getContactNumber())
                .email(dto.getEmail())
                .description(dto.getDescription())
                .location(dto.getLocation())
                .status(dto.getStatus() == null ? "ACTIVE" : dto.getStatus())
                .images(dto.getImages())
                .build();
    }
}
