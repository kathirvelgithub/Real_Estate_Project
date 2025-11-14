package com.example.Agent_Service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO for creating or updating an agent
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentRequest {

    @NotBlank(message = "First name is required")
    @Size(max = 100, message = "First name cannot exceed 100 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100, message = "Last name cannot exceed 100 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phone;

    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;

    @NotBlank(message = "License number is required")
    @Size(max = 50, message = "License number cannot exceed 50 characters")
    private String licenseNumber;

    @NotBlank(message = "Agency is required")
    private String agency;

    @Size(max = 100, message = "Specialization cannot exceed 100 characters")
    private String specialization;

    @Size(max = 2000, message = "Biography cannot exceed 2000 characters")
    private String biography;

    @Min(value = 0, message = "Years of experience cannot be negative")
    @Max(value = 50, message = "Years of experience cannot exceed 50")
    private Integer yearsOfExperience;

    private String website;
    private String linkedIn;
    private String facebook;
    private String instagram;

    @Size(max = 500, message = "Service areas cannot exceed 500 characters")
    private String serviceAreas;

    @Size(max = 200, message = "Languages cannot exceed 200 characters")
    private String languages;

    @DecimalMin(value = "0.0", message = "Commission rate cannot be negative")
    @DecimalMax(value = "10.0", message = "Commission rate cannot exceed 10%")
    private BigDecimal commissionRate;

    private Boolean availableForNewClients;

    private String profileImageUrl;
    private String coverImageUrl;

    @Size(max = 1000, message = "Achievements cannot exceed 1000 characters")
    private String achievements;

    @Size(max = 1000, message = "Certifications cannot exceed 1000 characters")
    private String certifications;

    private String officeAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}