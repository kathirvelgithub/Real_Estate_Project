package com.example.Agent_Service.entity;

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
 * Agent entity representing a real estate agent in the system.
 * Contains professional information, contact details, and performance metrics.
 */
@Entity
@Table(name = "agents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Personal Information
    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false, length = 20)
    private String phone;

    // Authentication Information
    @Column(nullable = false)
    private String password; // Stored as encoded password (BCrypt)

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private AgentRole role = AgentRole.AGENT;

    // Professional Information
    @Column(nullable = false, length = 50)
    private String licenseNumber;

    @Column(nullable = false)
    private String agency;

    @Column(length = 100)
    private String specialization; // Residential, Commercial, Luxury, etc.

    @Column(length = 2000)
    private String biography;

    // Experience and Ratings
    @Column(nullable = false)
    @Builder.Default
    private Integer yearsOfExperience = 0;

    @Column(precision = 3, scale = 2)
    @Builder.Default
    private BigDecimal rating = BigDecimal.ZERO; // 0.0 to 5.0

    @Builder.Default
    private Integer totalReviews = 0;

    @Builder.Default
    private Integer propertiesSold = 0;

    @Builder.Default
    private Integer activeListings = 0;

    // Contact and Social Media
    private String website;
    private String linkedIn;
    private String facebook;
    private String instagram;

    // Service Areas (stored as comma-separated values or JSON)
    @Column(length = 500)
    private String serviceAreas;

    // Languages spoken
    @Column(length = 200)
    @Builder.Default
    private String languages = "English";

    // Commission and Pricing
    @Column(precision = 5, scale = 2)
    private BigDecimal commissionRate; // Percentage

    // Status and Availability
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private AgentStatus status = AgentStatus.ACTIVE;

    @Builder.Default
    private Boolean availableForNewClients = true;

    // Profile and Marketing
    private String profileImageUrl;
    private String coverImageUrl;

    @Column(length = 1000)
    private String achievements;

    @Column(length = 1000)
    private String certifications;

    // Address Information
    private String officeAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    // Audit Information
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    // Helper methods
    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getDisplayRating() {
        if (rating != null && totalReviews > 0) {
            return rating + " (" + totalReviews + " reviews)";
        }
        return "No reviews yet";
    }

    /**
     * Enum for agent status
     */
    public enum AgentStatus {
        ACTIVE,
        INACTIVE,
        SUSPENDED,
        VACATION,
        TERMINATED
    }

    /**
     * Enum for agent role/permissions
     */
    public enum AgentRole {
        AGENT,      // Regular agent - can manage own profile and listings
        SUPERVISOR, // Can manage team agents
        ADMIN       // Full administrative access
    }
}