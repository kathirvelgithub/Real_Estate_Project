package com.example.Property_Service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 100, message = "Title must be between 5 and 100 characters")
    private String title;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @NotBlank(message = "Property type is required")
    private String propertyType;

    @Min(value = 0, message = "Bedrooms must be 0 or more")
    @Max(value = 20, message = "Bedrooms cannot exceed 20")
    private Integer bedrooms;

    @Min(value = 0, message = "Bathrooms must be 0 or more")
    @Max(value = 20, message = "Bathrooms cannot exceed 20")
    private Integer bathrooms;

    @NotNull(message = "Area is required")
    @Min(value = 1, message = "Area must be greater than 0")
    private Double area;

    private String furnishingStatus; // FURNISHED, SEMI_FURNISHED, UNFURNISHED

    @Min(value = 1800, message = "Year built must be after 1800")
    @Max(value = 2100, message = "Year built must be before 2100")
    private Integer yearBuilt;

    @Min(value = 0, message = "Parking spaces must be 0 or more")
    private Integer parking;

    @NotBlank(message = "Property status is required")
    private String propertyStatus; // DRAFT, AVAILABLE, etc.

    @NotNull(message = "Availability status is required")
    private Boolean available;

    private Boolean featured;

    private Boolean verified;

    @NotNull(message = "Owner ID is required")
    private Long ownerId;

    @Size(max = 10, message = "Maximum 10 images allowed")
    @Builder.Default
    private List<String> images = new ArrayList<>();

    @Size(max = 20, message = "Maximum 20 amenities allowed")
    @Builder.Default
    private List<String> amenities = new ArrayList<>();

    private String address;

    @NotBlank(message = "City is required")
    private String city;

    private String state;

    private String zipCode;

    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    private Double latitude;

    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    private Double longitude;
}
