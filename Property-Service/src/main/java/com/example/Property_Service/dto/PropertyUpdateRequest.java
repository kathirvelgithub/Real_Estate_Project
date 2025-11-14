package com.example.Property_Service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyUpdateRequest {

    @Size(min = 5, max = 100, message = "Title must be between 5 and 100 characters")
    private String title;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @Min(value = 0, message = "Price must be positive")
    private Double price;

    @Min(value = 0, message = "Bedrooms must be 0 or more")
    @Max(value = 20, message = "Bedrooms cannot exceed 20")
    private Integer bedrooms;

    @Min(value = 0, message = "Bathrooms must be 0 or more")
    @Max(value = 20, message = "Bathrooms cannot exceed 20")
    private Integer bathrooms;

    @Min(value = 1, message = "Area must be greater than 0")
    private Double area;

    private String furnishingStatus;

    @Min(value = 1800, message = "Year built must be after 1800")
    @Max(value = 2100, message = "Year built must be before 2100")
    private Integer yearBuilt;

    @Min(value = 0, message = "Parking spaces must be 0 or more")
    private Integer parking;

    private String propertyStatus;

    private Boolean available;

    private Boolean featured;

    @Size(max = 10, message = "Maximum 10 images allowed")
    private List<String> images;

    @Size(max = 20, message = "Maximum 20 amenities allowed")
    private List<String> amenities;

    private String address;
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
