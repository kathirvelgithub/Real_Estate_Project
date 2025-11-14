package com.example.Agent_Service.dto;

import com.example.Agent_Service.entity.Agent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO for agent response/output
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phone;
    private String licenseNumber;
    private String agency;
    private String specialization;
    private String biography;
    
    private Integer yearsOfExperience;
    private BigDecimal rating;
    private Integer totalReviews;
    private String displayRating;
    private Integer propertiesSold;
    private Integer activeListings;
    
    private String website;
    private String linkedIn;
    private String facebook;
    private String instagram;
    
    private String serviceAreas;
    private String languages;
    private BigDecimal commissionRate;
    
    private Agent.AgentStatus status;
    private Boolean availableForNewClients;
    
    private String profileImageUrl;
    private String coverImageUrl;
    private String achievements;
    private String certifications;
    
    private String officeAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Convert Agent entity to AgentResponse DTO
     */
    public static AgentResponse fromEntity(Agent agent) {
        return AgentResponse.builder()
                .id(agent.getId())
                .firstName(agent.getFirstName())
                .lastName(agent.getLastName())
                .fullName(agent.getFullName())
                .email(agent.getEmail())
                .phone(agent.getPhone())
                .licenseNumber(agent.getLicenseNumber())
                .agency(agent.getAgency())
                .specialization(agent.getSpecialization())
                .biography(agent.getBiography())
                .yearsOfExperience(agent.getYearsOfExperience())
                .rating(agent.getRating())
                .totalReviews(agent.getTotalReviews())
                .displayRating(agent.getDisplayRating())
                .propertiesSold(agent.getPropertiesSold())
                .activeListings(agent.getActiveListings())
                .website(agent.getWebsite())
                .linkedIn(agent.getLinkedIn())
                .facebook(agent.getFacebook())
                .instagram(agent.getInstagram())
                .serviceAreas(agent.getServiceAreas())
                .languages(agent.getLanguages())
                .commissionRate(agent.getCommissionRate())
                .status(agent.getStatus())
                .availableForNewClients(agent.getAvailableForNewClients())
                .profileImageUrl(agent.getProfileImageUrl())
                .coverImageUrl(agent.getCoverImageUrl())
                .achievements(agent.getAchievements())
                .certifications(agent.getCertifications())
                .officeAddress(agent.getOfficeAddress())
                .city(agent.getCity())
                .state(agent.getState())
                .zipCode(agent.getZipCode())
                .country(agent.getCountry())
                .createdAt(agent.getCreatedAt())
                .updatedAt(agent.getUpdatedAt())
                .build();
    }
}