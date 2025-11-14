package com.example.Customer_Service.model;

import com.example.Customer_Service.enums.ContactPreference;
import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.enums.PropertyType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Customer entity representing a customer of the Real Estate system.
 * Enhanced with real estate specific fields, preferences, and audit information.
 */
@Entity
@Table(name = "customers")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    /**
     * Stored as an encoded password (BCrypt recommended).
     */
    private String password;

    // Customer Type and Status
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private CustomerType customerType = CustomerType.BUYER;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private CustomerStatus status = CustomerStatus.ACTIVE;

    // Budget Information
    private BigDecimal budgetMin;
    private BigDecimal budgetMax;

    // Preferred Locations (comma-separated or JSON)
    @Column(length = 1000)
    private String preferredLocations;

    // Property Type Preferences (comma-separated)
    @ElementCollection
    @CollectionTable(name = "customer_property_preferences", joinColumns = @JoinColumn(name = "customer_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "property_type")
    @Builder.Default
    private List<PropertyType> propertyTypePreferences = new ArrayList<>();

    // Contact Preferences
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private ContactPreference contactPreference = ContactPreference.ANY;

    // KYC and Verification
    @Builder.Default
    private Boolean kycVerified = false;

    private String profilePicture; // URL or file path

    // Audit Fields
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDateTime lastLoginAt;

    // Security Fields
    @Builder.Default
    private Boolean accountLocked = false;

    @Builder.Default
    private Integer failedLoginAttempts = 0;

    // Favorites and History (stored as comma-separated IDs or JSON)
    @Column(length = 2000)
    private String favoritePropertyIds; // e.g., "1,2,3,4"

    @Column(length = 2000)
    private String viewingHistory; // Property IDs viewed

    // Customer Notes
    @Column(length = 2000)
    private String notes;

    // Address Information
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;

}

