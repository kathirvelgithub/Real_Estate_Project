package com.example.Customer_Service.dto;

import com.example.Customer_Service.enums.ContactPreference;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.enums.PropertyType;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileRequest {

    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Size(min = 5, max = 30, message = "Phone must be between 5 and 30 characters")
    private String phone;

    private CustomerType customerType;

    private BigDecimal budgetMin;
    private BigDecimal budgetMax;

    private String preferredLocations;

    private List<PropertyType> propertyTypePreferences;

    private ContactPreference contactPreference;

    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    private String profilePicture;
}
