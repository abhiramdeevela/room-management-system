package com.homestay.reservation.service;

import com.homestay.reservation.dto.MasterDataDto.AmenityDto;
import java.util.List;

public interface AmenityService {
    List<AmenityDto> getAllAmenities();
    AmenityDto getAmenityById(Long id);
    AmenityDto createAmenity(AmenityDto amenityDto);
    AmenityDto updateAmenity(Long id, AmenityDto amenityDto);
    void deleteAmenity(Long id);
}
