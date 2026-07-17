package com.homestay.reservation.service.impl;

import com.homestay.reservation.dto.MasterDataDto.AmenityDto;
import com.homestay.reservation.entity.Amenity;
import com.homestay.reservation.exception.ResourceNotFoundException;
import com.homestay.reservation.repository.AmenityRepository;
import com.homestay.reservation.service.AmenityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AmenityServiceImpl implements AmenityService {

    @Autowired
    private AmenityRepository amenityRepository;

    @Override
    public List<AmenityDto> getAllAmenities() {
        return amenityRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AmenityDto getAmenityById(Long id) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));
        return convertToDto(amenity);
    }

    @Override
    @Transactional
    public AmenityDto createAmenity(AmenityDto amenityDto) {
        Amenity amenity = convertToEntity(amenityDto);
        Amenity saved = amenityRepository.save(amenity);
        return convertToDto(saved);
    }

    @Override
    @Transactional
    public AmenityDto updateAmenity(Long id, AmenityDto amenityDto) {
        Amenity amenity = amenityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Amenity not found with id: " + id));

        amenity.setName(amenityDto.getName());
        amenity.setDescription(amenityDto.getDescription());

        Amenity updated = amenityRepository.save(amenity);
        return convertToDto(updated);
    }

    @Override
    @Transactional
    public void deleteAmenity(Long id) {
        if (!amenityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Amenity not found with id: " + id);
        }
        amenityRepository.deleteById(id);
    }

    private AmenityDto convertToDto(Amenity amenity) {
        return AmenityDto.builder()
                .id(amenity.getId())
                .name(amenity.getName())
                .description(amenity.getDescription())
                .build();
    }

    private Amenity convertToEntity(AmenityDto dto) {
        return Amenity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }
}
