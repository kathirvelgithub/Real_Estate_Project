package com.example.Customer_Service.service;

import com.example.Customer_Service.dto.*;
import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {

    // Customer Registration (Authentication handled by Auth Service)
    CustomerResponse register(CustomerRegisterRequest request);

    // Customer CRUD
    List<CustomerResponse> findAll();
    Page<CustomerResponse> findAll(Pageable pageable);
    CustomerResponse findById(Long id);
    CustomerResponse updateProfile(Long id, UpdateProfileRequest request);
    void deleteCustomer(Long id);

    // Password Management
    void changePassword(Long id, ChangePasswordRequest request);

    // Search and Filter
    List<CustomerResponse> searchByName(String name);
    List<CustomerResponse> searchByEmail(String email);
    List<CustomerResponse> searchByPhone(String phone);
    Page<CustomerResponse> searchCustomers(String searchTerm, Pageable pageable);
    Page<CustomerResponse> filterCustomers(CustomerType customerType, CustomerStatus status, Pageable pageable);

    // Favorites and Preferences
    void addFavoriteProperty(Long customerId, Long propertyId);
    void removeFavoriteProperty(Long customerId, Long propertyId);
    List<Long> getFavoriteProperties(Long customerId);
    void addViewingHistory(Long customerId, Long propertyId);

    // Account Management
    void activateAccount(Long id);
    void deactivateAccount(Long id);
    void blockAccount(Long id);
    void verifyKyc(Long id);
}

