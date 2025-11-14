package com.example.Customer_Service.dto;

import com.example.Customer_Service.enums.ContactPreference;
import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.enums.PropertyType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for returning customer information to clients.
 * Note: password is intentionally omitted for safety.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    
    private CustomerType customerType;
    private CustomerStatus status;
    
    private BigDecimal budgetMin;
    private BigDecimal budgetMax;
    
    private String preferredLocations;
    private List<PropertyType> propertyTypePreferences;
    private ContactPreference contactPreference;
    
    private Boolean kycVerified;
    private String profilePicture;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime lastLoginAt;
    
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;
    
    private String favoritePropertyIds;
    private String viewingHistory;
    private String notes;
}

