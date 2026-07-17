package com.homestay.reservation.service;

import com.homestay.reservation.dto.MasterDataDto.PropertyDto;
import java.util.List;

public interface PropertyService {
    List<PropertyDto> getAllProperties();
    PropertyDto getPropertyById(Long id);
    PropertyDto createProperty(PropertyDto propertyDto);
    PropertyDto updateProperty(Long id, PropertyDto propertyDto);
    void deleteProperty(Long id);
}
