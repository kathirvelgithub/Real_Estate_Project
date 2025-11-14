package com.example.Property_Service.mapper;

import com.example.Property_Service.dto.PropertyRequest;
import com.example.Property_Service.dto.PropertyResponse;
import com.example.Property_Service.dto.PropertyUpdateRequest;
import com.example.Property_Service.entity.Property;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class PropertyMapper {

    /**
     * Convert PropertyRequest DTO to Property entity
     */
    public static Property toEntity(PropertyRequest request) {
        return Property.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .price(request.getPrice())
                .propertyType(request.getPropertyType())
                .bedrooms(request.getBedrooms())
                .bathrooms(request.getBathrooms())
                .area(request.getArea())
                .furnishingStatus(request.getFurnishingStatus())
                .yearBuilt(request.getYearBuilt())
                .parking(request.getParking())
                .propertyStatus(request.getPropertyStatus() != null ? request.getPropertyStatus() : "DRAFT")
                .available(request.getAvailable() != null ? request.getAvailable() : false)
                .featured(request.getFeatured() != null ? request.getFeatured() : false)
                .verified(request.getVerified() != null ? request.getVerified() : false)
                .ownerId(request.getOwnerId())
                .images(request.getImages() != null ? request.getImages() : new ArrayList<>())
                .amenities(request.getAmenities() != null ? request.getAmenities() : new ArrayList<>())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .zipCode(request.getZipCode())
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .viewCount(0)
                .favoriteCount(0)
                .build();
    }

    /**
     * Convert Property entity to PropertyResponse DTO
     */
    public static PropertyResponse toResponse(Property property) {
        return PropertyResponse.builder()
                .id(property.getId())
                .title(property.getTitle())
                .description(property.getDescription())
                .location(property.getLocation())
                .price(property.getPrice())
                .propertyType(property.getPropertyType())
                .bedrooms(property.getBedrooms())
                .bathrooms(property.getBathrooms())
                .area(property.getArea())
                .furnishingStatus(property.getFurnishingStatus())
                .yearBuilt(property.getYearBuilt())
                .parking(property.getParking())
                .propertyStatus(property.getPropertyStatus())
                .available(property.getAvailable())
                .featured(property.getFeatured())
                .verified(property.getVerified())
                .ownerId(property.getOwnerId())
                .images(property.getImages() != null ? property.getImages() : new ArrayList<>())
                .amenities(property.getAmenities() != null ? property.getAmenities() : new ArrayList<>())
                .address(property.getAddress())
                .city(property.getCity())
                .state(property.getState())
                .zipCode(property.getZipCode())
                .latitude(property.getLatitude())
                .longitude(property.getLongitude())
                .viewCount(property.getViewCount())
                .favoriteCount(property.getFavoriteCount())
                .createdAt(property.getCreatedAt())
                .updatedAt(property.getUpdatedAt())
                .publishedAt(property.getPublishedAt())
                .build();
    }

    /**
     * Update existing Property entity from PropertyUpdateRequest
     */
    public static void updateEntityFromRequest(Property property, PropertyUpdateRequest request) {
        if (request.getTitle() != null) {
            property.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            property.setDescription(request.getDescription());
        }
        if (request.getPrice() != null) {
            property.setPrice(request.getPrice());
        }
        if (request.getBedrooms() != null) {
            property.setBedrooms(request.getBedrooms());
        }
        if (request.getBathrooms() != null) {
            property.setBathrooms(request.getBathrooms());
        }
        if (request.getArea() != null) {
            property.setArea(request.getArea());
        }
        if (request.getFurnishingStatus() != null) {
            property.setFurnishingStatus(request.getFurnishingStatus());
        }
        if (request.getYearBuilt() != null) {
            property.setYearBuilt(request.getYearBuilt());
        }
        if (request.getParking() != null) {
            property.setParking(request.getParking());
        }
        if (request.getPropertyStatus() != null) {
            property.setPropertyStatus(request.getPropertyStatus());
            // Auto-publish when status changes to AVAILABLE
            if ("AVAILABLE".equals(request.getPropertyStatus()) && property.getPublishedAt() == null) {
                property.setPublishedAt(LocalDateTime.now());
            }
        }
        if (request.getAvailable() != null) {
            property.setAvailable(request.getAvailable());
        }
        if (request.getFeatured() != null) {
            property.setFeatured(request.getFeatured());
        }
        if (request.getImages() != null) {
            property.setImages(request.getImages());
        }
        if (request.getAmenities() != null) {
            property.setAmenities(request.getAmenities());
        }
        if (request.getAddress() != null) {
            property.setAddress(request.getAddress());
        }
        if (request.getCity() != null) {
            property.setCity(request.getCity());
        }
        if (request.getState() != null) {
            property.setState(request.getState());
        }
        if (request.getZipCode() != null) {
            property.setZipCode(request.getZipCode());
        }
        if (request.getLatitude() != null) {
            property.setLatitude(request.getLatitude());
        }
        if (request.getLongitude() != null) {
            property.setLongitude(request.getLongitude());
        }
    }
}
