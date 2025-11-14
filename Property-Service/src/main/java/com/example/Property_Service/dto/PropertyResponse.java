package com.example.Property_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyResponse {

    private Long id;
    private String title;
    private String description;
    private String location;
    private Double price;
    private String propertyType;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double area;
    private String furnishingStatus;
    private Integer yearBuilt;
    private Integer parking;
    private String propertyStatus;
    private Boolean available;
    private Boolean featured;
    private Boolean verified;
    private Long ownerId;
    
    @Builder.Default
    private List<String> images = new ArrayList<>();
    
    @Builder.Default
    private List<String> amenities = new ArrayList<>();
    
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private Double latitude;
    private Double longitude;
    
    private Integer viewCount;
    private Integer favoriteCount;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime publishedAt;
}
