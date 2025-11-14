package com.example.Property_Service.service;

import com.example.Property_Service.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PropertyService {

    /**
     * Add a new property
     */
    PropertyResponse addProperty(PropertyRequest request);

    /**
     * Get all properties with pagination
     */
    Page<PropertyResponse> getAllProperties(Pageable pageable);

    /**
     * Get property by ID
     */
    PropertyResponse getPropertyById(Long id);

    /**
     * Update property
     */
    PropertyResponse updateProperty(Long id, PropertyUpdateRequest request);

    /**
     * Delete property (soft delete)
     */
    void deleteProperty(Long id);

    /**
     * Search properties by location
     */
    List<PropertyResponse> getPropertiesByLocation(String location);

    /**
     * Search properties by type
     */
    List<PropertyResponse> getPropertiesByType(String type);

    /**
     * Search properties by city
     */
    List<PropertyResponse> getPropertiesByCity(String city);

    /**
     * Search properties with advanced filters
     */
    Page<PropertyResponse> searchProperties(PropertySearchRequest searchRequest, Pageable pageable);

    /**
     * Get available properties
     */
    Page<PropertyResponse> getAvailableProperties(Pageable pageable);

    /**
     * Get featured properties
     */
    List<PropertyResponse> getFeaturedProperties();

    /**
     * Get recently added properties
     */
    List<PropertyResponse> getRecentProperties(int limit);

    /**
     * Update property status
     */
    PropertyResponse updatePropertyStatus(Long id, String status);

    /**
     * Publish property (change status to AVAILABLE)
     */
    PropertyResponse publishProperty(Long id);

    /**
     * Mark property as sold
     */
    PropertyResponse markAsSold(Long id);

    /**
     * Mark property as rented
     */
    PropertyResponse markAsRented(Long id);

    /**
     * Increment view count
     */
    void incrementViewCount(Long id);

    /**
     * Get properties by owner
     */
    List<PropertyResponse> getPropertiesByOwner(Long ownerId);
}
