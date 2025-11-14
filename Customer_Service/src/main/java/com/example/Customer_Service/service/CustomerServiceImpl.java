package com.example.Customer_Service.service;

import com.example.Customer_Service.dto.*;
import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.model.Customer;
import com.example.Customer_Service.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final PasswordEncoder passwordEncoder;

    public CustomerServiceImpl(CustomerRepository repository,
                               PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    // ==================== Registration and Authentication ====================

    @Override
    public CustomerResponse register(CustomerRegisterRequest request) {
        if (repository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }

        Customer customer = Customer.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(passwordEncoder.encode(request.getPassword()))
                .customerType(CustomerType.BUYER)
                .status(CustomerStatus.ACTIVE)
                .kycVerified(false)
                .accountLocked(false)
                .failedLoginAttempts(0)
                .build();

        Customer saved = repository.save(customer);
        return toResponse(saved);
    }

    // Authentication methods removed - handled by centralized Auth Service

    // ==================== Customer CRUD ====================

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> findAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse findById(Long id) {
        return repository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
    }

    @Override
    public CustomerResponse updateProfile(Long id, UpdateProfileRequest request) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        if (request.getName() != null) customer.setName(request.getName());
        if (request.getPhone() != null) customer.setPhone(request.getPhone());
        if (request.getCustomerType() != null) customer.setCustomerType(request.getCustomerType());
        if (request.getBudgetMin() != null) customer.setBudgetMin(request.getBudgetMin());
        if (request.getBudgetMax() != null) customer.setBudgetMax(request.getBudgetMax());
        if (request.getPreferredLocations() != null) customer.setPreferredLocations(request.getPreferredLocations());
        if (request.getPropertyTypePreferences() != null) customer.setPropertyTypePreferences(request.getPropertyTypePreferences());
        if (request.getContactPreference() != null) customer.setContactPreference(request.getContactPreference());
        if (request.getAddress() != null) customer.setAddress(request.getAddress());
        if (request.getCity() != null) customer.setCity(request.getCity());
        if (request.getState() != null) customer.setState(request.getState());
        if (request.getZipCode() != null) customer.setZipCode(request.getZipCode());
        if (request.getCountry() != null) customer.setCountry(request.getCountry());
        if (request.getProfilePicture() != null) customer.setProfilePicture(request.getProfilePicture());

        Customer updated = repository.save(customer);
        return toResponse(updated);
    }

    @Override
    public void deleteCustomer(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        
        // Soft delete: deactivate instead of hard delete
        customer.setStatus(CustomerStatus.INACTIVE);
        repository.save(customer);
    }

    // ==================== Password Management ====================

    @Override
    public void changePassword(Long id, ChangePasswordRequest request) {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Passwords do not match");
        }

        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        if (!passwordEncoder.matches(request.getCurrentPassword(), customer.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Current password is incorrect");
        }

        customer.setPassword(passwordEncoder.encode(request.getNewPassword()));
        repository.save(customer);
    }

    // Password reset methods removed - handled by centralized Auth Service

    // ==================== Search and Filter ====================

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> searchByEmail(String email) {
        return repository.findByEmailContainingIgnoreCase(email).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> searchByPhone(String phone) {
        return repository.findByPhoneContaining(phone).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> searchCustomers(String searchTerm, Pageable pageable) {
        return repository.searchCustomers(searchTerm, pageable).map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> filterCustomers(CustomerType customerType, CustomerStatus status, Pageable pageable) {
        return repository.findByFilters(customerType, status, pageable).map(this::toResponse);
    }

    // ==================== Favorites and Preferences ====================

    @Override
    public void addFavoriteProperty(Long customerId, Long propertyId) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        String favorites = customer.getFavoritePropertyIds();
        if (favorites == null || favorites.isEmpty()) {
            customer.setFavoritePropertyIds(String.valueOf(propertyId));
        } else {
            List<String> favList = Arrays.asList(favorites.split(","));
            if (!favList.contains(String.valueOf(propertyId))) {
                customer.setFavoritePropertyIds(favorites + "," + propertyId);
            }
        }
        repository.save(customer);
    }

    @Override
    public void removeFavoriteProperty(Long customerId, Long propertyId) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        String favorites = customer.getFavoritePropertyIds();
        if (favorites != null && !favorites.isEmpty()) {
            List<String> favList = Arrays.stream(favorites.split(","))
                    .filter(id -> !id.equals(String.valueOf(propertyId)))
                    .collect(Collectors.toList());
            customer.setFavoritePropertyIds(String.join(",", favList));
            repository.save(customer);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<Long> getFavoriteProperties(Long customerId) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        String favorites = customer.getFavoritePropertyIds();
        if (favorites == null || favorites.isEmpty()) {
            return Collections.emptyList();
        }

        return Arrays.stream(favorites.split(","))
                .map(Long::parseLong)
                .collect(Collectors.toList());
    }

    @Override
    public void addViewingHistory(Long customerId, Long propertyId) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));

        String history = customer.getViewingHistory();
        if (history == null || history.isEmpty()) {
            customer.setViewingHistory(String.valueOf(propertyId));
        } else {
            // Add to beginning (most recent first)
            customer.setViewingHistory(propertyId + "," + history);
        }
        repository.save(customer);
    }

    // ==================== Account Management ====================

    @Override
    public void activateAccount(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        customer.setStatus(CustomerStatus.ACTIVE);
        customer.setAccountLocked(false);
        customer.setFailedLoginAttempts(0);
        repository.save(customer);
    }

    @Override
    public void deactivateAccount(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        customer.setStatus(CustomerStatus.INACTIVE);
        repository.save(customer);
    }

    @Override
    public void blockAccount(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        customer.setStatus(CustomerStatus.BLOCKED);
        repository.save(customer);
    }

    @Override
    public void verifyKyc(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        customer.setKycVerified(true);
        repository.save(customer);
    }

    // ==================== Helper Methods ====================

    private CustomerResponse toResponse(Customer c) {
        return CustomerResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .email(c.getEmail())
                .phone(c.getPhone())
                .customerType(c.getCustomerType())
                .status(c.getStatus())
                .budgetMin(c.getBudgetMin())
                .budgetMax(c.getBudgetMax())
                .preferredLocations(c.getPreferredLocations())
                .propertyTypePreferences(c.getPropertyTypePreferences())
                .contactPreference(c.getContactPreference())
                .kycVerified(c.getKycVerified())
                .profilePicture(c.getProfilePicture())
                .createdAt(c.getCreatedAt())
                .updatedAt(c.getUpdatedAt())
                .lastLoginAt(c.getLastLoginAt())
                .address(c.getAddress())
                .city(c.getCity())
                .state(c.getState())
                .zipCode(c.getZipCode())
                .country(c.getCountry())
                .favoritePropertyIds(c.getFavoritePropertyIds())
                .viewingHistory(c.getViewingHistory())
                .notes(c.getNotes())
                .build();
    }
}
