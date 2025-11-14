package com.example.Property_Service.controller;

import com.example.Property_Service.dto.*;
import com.example.Property_Service.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    /**
     * Add a new property
     * POST /api/properties
     */
    @PostMapping
    public ResponseEntity<PropertyResponse> addProperty(@Valid @RequestBody PropertyRequest request) {
        PropertyResponse response = propertyService.addProperty(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get all properties with pagination
     * GET /api/properties?page=0&size=20&sort=createdAt,desc
     */
    @GetMapping
    public ResponseEntity<Page<PropertyResponse>> getAllProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<PropertyResponse> properties = propertyService.getAllProperties(pageable);

        return ResponseEntity.ok(properties);
    }

    /**
     * Get property by ID
     * GET /api/properties/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<PropertyResponse> getPropertyById(@PathVariable Long id) {
        PropertyResponse property = propertyService.getPropertyById(id);
        // Increment view count
        propertyService.incrementViewCount(id);
        return ResponseEntity.ok(property);
    }

    /**
     * Update property
     * PUT /api/properties/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<PropertyResponse> updateProperty(
            @PathVariable Long id,
            @Valid @RequestBody PropertyUpdateRequest request) {
        PropertyResponse response = propertyService.updateProperty(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete property (soft delete)
     * DELETE /api/properties/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long id) {
        propertyService.deleteProperty(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get properties by location
     * GET /api/properties/location/{location}
     */
    @GetMapping("/location/{location}")
    public ResponseEntity<List<PropertyResponse>> getPropertiesByLocation(@PathVariable String location) {
        List<PropertyResponse> properties = propertyService.getPropertiesByLocation(location);
        return ResponseEntity.ok(properties);
    }

    /**
     * Get properties by type
     * GET /api/properties/type/{type}
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<PropertyResponse>> getPropertiesByType(@PathVariable String type) {
        List<PropertyResponse> properties = propertyService.getPropertiesByType(type);
        return ResponseEntity.ok(properties);
    }

    /**
     * Get properties by city
     * GET /api/properties/city/{city}
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<PropertyResponse>> getPropertiesByCity(@PathVariable String city) {
        List<PropertyResponse> properties = propertyService.getPropertiesByCity(city);
        return ResponseEntity.ok(properties);
    }

    /**
     * Advanced search with multiple filters
     * POST /api/properties/search
     */
    @PostMapping("/search")
    public ResponseEntity<Page<PropertyResponse>> searchProperties(
            @RequestBody PropertySearchRequest searchRequest,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<PropertyResponse> properties = propertyService.searchProperties(searchRequest, pageable);

        return ResponseEntity.ok(properties);
    }

    /**
     * Get available properties
     * GET /api/properties/available
     */
    @GetMapping("/available")
    public ResponseEntity<Page<PropertyResponse>> getAvailableProperties(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<PropertyResponse> properties = propertyService.getAvailableProperties(pageable);

        return ResponseEntity.ok(properties);
    }

    /**
     * Get featured properties
     * GET /api/properties/featured
     */
    @GetMapping("/featured")
    public ResponseEntity<List<PropertyResponse>> getFeaturedProperties() {
        List<PropertyResponse> properties = propertyService.getFeaturedProperties();
        return ResponseEntity.ok(properties);
    }

    /**
     * Get recent properties
     * GET /api/properties/recent?limit=10
     */
    @GetMapping("/recent")
    public ResponseEntity<List<PropertyResponse>> getRecentProperties(
            @RequestParam(defaultValue = "10") int limit) {
        List<PropertyResponse> properties = propertyService.getRecentProperties(limit);
        return ResponseEntity.ok(properties);
    }

    /**
     * Update property status
     * PUT /api/properties/{id}/status
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<PropertyResponse> updatePropertyStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        PropertyResponse response = propertyService.updatePropertyStatus(id, status);
        return ResponseEntity.ok(response);
    }

    /**
     * Publish property
     * PUT /api/properties/{id}/publish
     */
    @PutMapping("/{id}/publish")
    public ResponseEntity<PropertyResponse> publishProperty(@PathVariable Long id) {
        PropertyResponse response = propertyService.publishProperty(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Mark property as sold
     * PUT /api/properties/{id}/sold
     */
    @PutMapping("/{id}/sold")
    public ResponseEntity<PropertyResponse> markAsSold(@PathVariable Long id) {
        PropertyResponse response = propertyService.markAsSold(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Mark property as rented
     * PUT /api/properties/{id}/rented
     */
    @PutMapping("/{id}/rented")
    public ResponseEntity<PropertyResponse> markAsRented(@PathVariable Long id) {
        PropertyResponse response = propertyService.markAsRented(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Get properties by owner
     * GET /api/properties/owner/{ownerId}
     */
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<PropertyResponse>> getPropertiesByOwner(@PathVariable Long ownerId) {
        List<PropertyResponse> properties = propertyService.getPropertiesByOwner(ownerId);
        return ResponseEntity.ok(properties);
    }
}
