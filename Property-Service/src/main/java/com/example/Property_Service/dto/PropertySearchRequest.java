package com.example.Property_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertySearchRequest {

    private String location;
    private String city;
    private String propertyType;
    private Double minPrice;
    private Double maxPrice;
    private Integer minBedrooms;
    private Integer maxBedrooms;
    private Integer minBathrooms;
    private Integer maxBathrooms;
    private Double minArea;
    private Double maxArea;
    private String furnishingStatus;
    private String propertyStatus;
    private Boolean available;
    private Boolean featured;
    private Boolean verified;
}
