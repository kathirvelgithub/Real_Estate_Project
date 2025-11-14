package com.example.Property_Service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "properties")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Basic Information
    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private Double price;

    // Property Details
    @Column(nullable = false, length = 50)
    private String propertyType; // Apartment, Villa, Plot, House, Commercial, PentHouse

    private Integer bedrooms;

    private Integer bathrooms;

    @Column(nullable = false)
    private Double area; // in square feet

    private String furnishingStatus; // FURNISHED, SEMI_FURNISHED, UNFURNISHED

    private Integer yearBuilt;

    private Integer parking; // number of parking spaces

    // Status & Ownership
    @Column(nullable = false, length = 50)
    private String propertyStatus; // DRAFT, AVAILABLE, SOLD, RENTED, UNDER_NEGOTIATION, ARCHIVED

    @Column(nullable = false)
    private Boolean available;

    private Boolean featured; // Premium/featured listing

    private Boolean verified; // Admin verified

    @Column(nullable = false)
    private Long ownerId; // references customer ID

    // Media & Amenities
    @ElementCollection
    @CollectionTable(name = "property_images", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "image_url")
    @Builder.Default
    private List<String> images = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "property_amenities", joinColumns = @JoinColumn(name = "property_id"))
    @Column(name = "amenity")
    @Builder.Default
    private List<String> amenities = new ArrayList<>();

    // Location Details
    private String address;

    private String city;

    private String state;

    private String zipCode;

    private Double latitude;

    private Double longitude;

    // Analytics
    @Builder.Default
    private Integer viewCount = 0;

    @Builder.Default
    private Integer favoriteCount = 0;

    // Timestamps
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    private LocalDateTime publishedAt;
}
