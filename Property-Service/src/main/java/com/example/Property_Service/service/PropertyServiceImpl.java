package com.example.Property_Service.service;

import com.example.Property_Service.dto.*;
import com.example.Property_Service.entity.Property;
import com.example.Property_Service.exception.OwnerNotFoundException;
import com.example.Property_Service.exception.PropertyNotFoundException;
import com.example.Property_Service.mapper.PropertyMapper;
import com.example.Property_Service.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PropertyServiceImpl implements PropertyService {

    private final PropertyRepository propertyRepository;
    // private final CustomerServiceClient customerServiceClient; // Will add later with Feign

    @Override
    public PropertyResponse addProperty(PropertyRequest request) {
        log.info("Adding new property: {}", request.getTitle());

        // TODO: Validate owner exists using Feign Client
        // CustomerResponse customer = customerServiceClient.getCustomer(request.getOwnerId());
        // if (customer == null) {
        //     throw new OwnerNotFoundException(request.getOwnerId());
        // }

        Property property = PropertyMapper.toEntity(request);
        Property savedProperty = propertyRepository.save(property);

        log.info("Property created with id: {}", savedProperty.getId());
        return PropertyMapper.toResponse(savedProperty);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponse> getAllProperties(Pageable pageable) {
        log.info("Fetching all properties with pagination");
        Page<Property> properties = propertyRepository.findAll(pageable);
        return properties.map(PropertyMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public PropertyResponse getPropertyById(Long id) {
        log.info("Fetching property with id: {}", id);
        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));
        return PropertyMapper.toResponse(property);
    }

    @Override
    public PropertyResponse updateProperty(Long id, PropertyUpdateRequest request) {
        log.info("Updating property with id: {}", id);

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        PropertyMapper.updateEntityFromRequest(property, request);
        Property updatedProperty = propertyRepository.save(property);

        log.info("Property updated successfully: {}", id);
        return PropertyMapper.toResponse(updatedProperty);
    }

    @Override
    public void deleteProperty(Long id) {
        log.info("Deleting property with id: {}", id);

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        // Soft delete by changing status
        property.setPropertyStatus("ARCHIVED");
        property.setAvailable(false);
        propertyRepository.save(property);

        log.info("Property archived successfully: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getPropertiesByLocation(String location) {
        log.info("Fetching properties by location: {}", location);
        List<Property> properties = propertyRepository.findByLocation(location);
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getPropertiesByType(String type) {
        log.info("Fetching properties by type: {}", type);
        List<Property> properties = propertyRepository.findByPropertyType(type);
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getPropertiesByCity(String city) {
        log.info("Fetching properties by city: {}", city);
        List<Property> properties = propertyRepository.findByCity(city);
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponse> searchProperties(PropertySearchRequest searchRequest, Pageable pageable) {
        log.info("Searching properties with filters: {}", searchRequest);

        Page<Property> properties = propertyRepository.searchProperties(
                searchRequest.getLocation(),
                searchRequest.getCity(),
                searchRequest.getPropertyType(),
                searchRequest.getMinPrice(),
                searchRequest.getMaxPrice(),
                searchRequest.getMinBedrooms(),
                searchRequest.getMaxBedrooms(),
                searchRequest.getFurnishingStatus(),
                searchRequest.getPropertyStatus(),
                searchRequest.getAvailable(),
                pageable
        );

        return properties.map(PropertyMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PropertyResponse> getAvailableProperties(Pageable pageable) {
        log.info("Fetching available properties");
        Page<Property> properties = propertyRepository.findByAvailableTrue(pageable);
        return properties.map(PropertyMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getFeaturedProperties() {
        log.info("Fetching featured properties");
        List<Property> properties = propertyRepository.findByFeaturedTrueOrderByCreatedAtDesc();
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getRecentProperties(int limit) {
        log.info("Fetching recent properties, limit: {}", limit);
        Pageable pageable = PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Property> properties = propertyRepository.findAll(pageable);
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PropertyResponse updatePropertyStatus(Long id, String status) {
        log.info("Updating property status for id: {} to: {}", id, status);

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        property.setPropertyStatus(status);

        if ("AVAILABLE".equals(status)) {
            property.setAvailable(true);
            if (property.getPublishedAt() == null) {
                property.setPublishedAt(LocalDateTime.now());
            }
        } else if ("SOLD".equals(status) || "RENTED".equals(status) || "ARCHIVED".equals(status)) {
            property.setAvailable(false);
        }

        Property updatedProperty = propertyRepository.save(property);
        return PropertyMapper.toResponse(updatedProperty);
    }

    @Override
    public PropertyResponse publishProperty(Long id) {
        return updatePropertyStatus(id, "AVAILABLE");
    }

    @Override
    public PropertyResponse markAsSold(Long id) {
        return updatePropertyStatus(id, "SOLD");
    }

    @Override
    public PropertyResponse markAsRented(Long id) {
        return updatePropertyStatus(id, "RENTED");
    }

    @Override
    public void incrementViewCount(Long id) {
        log.info("Incrementing view count for property: {}", id);

        Property property = propertyRepository.findById(id)
                .orElseThrow(() -> new PropertyNotFoundException(id));

        property.setViewCount(property.getViewCount() + 1);
        propertyRepository.save(property);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PropertyResponse> getPropertiesByOwner(Long ownerId) {
        log.info("Fetching properties for owner: {}", ownerId);
        List<Property> properties = propertyRepository.findByOwnerId(ownerId);
        return properties.stream()
                .map(PropertyMapper::toResponse)
                .collect(Collectors.toList());
    }
}
