package com.example.Customer_Service.controller;

import com.example.Customer_Service.dto.*;
import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // ==================== Registration ====================

    /**
     * Register a new customer (Public endpoint)
     */
    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> register(@Valid @RequestBody CustomerRegisterRequest request,
                                                     UriComponentsBuilder uriBuilder) {
        CustomerResponse created = service.register(request);
        URI location = uriBuilder.path("/api/customers/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    // ==================== Customer CRUD ====================

    /**
     * Get all customers (paginated)
     */
    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection) {
        
        Sort sort = sortDirection.equalsIgnoreCase("DESC") 
                ? Sort.by(sortBy).descending() 
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return ResponseEntity.ok(service.findAll(pageable));
    }

    /**
     * Get customer by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    /**
     * Update customer profile
     */
    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponse> updateProfile(
            @PathVariable Long id,
            @Valid @RequestBody UpdateProfileRequest request) {
        CustomerResponse updated = service.updateProfile(id, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Delete customer (soft delete - deactivates account)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return ResponseEntity.ok(Map.of("message", "Customer deleted successfully"));
    }

    // ==================== Password Management ====================

    /**
     * Change password
     */
    @PostMapping("/{id}/change-password")
    public ResponseEntity<Map<String, String>> changePassword(
            @PathVariable Long id,
            @Valid @RequestBody ChangePasswordRequest request) {
        service.changePassword(id, request);
        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }

    // ==================== Search and Filter ====================

    /**
     * Search customers by keyword (name, email, phone)
     */
    @GetMapping("/search")
    public ResponseEntity<Page<CustomerResponse>> searchCustomers(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.searchCustomers(keyword, pageable));
    }

    /**
     * Filter customers by type and status
     */
    @GetMapping("/filter")
    public ResponseEntity<Page<CustomerResponse>> filterCustomers(
            @RequestParam(required = false) CustomerType customerType,
            @RequestParam(required = false) CustomerStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(service.filterCustomers(customerType, status, pageable));
    }

    /**
     * Search by name
     */
    @GetMapping("/search/name")
    public ResponseEntity<List<CustomerResponse>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }

    /**
     * Search by email
     */
    @GetMapping("/search/email")
    public ResponseEntity<List<CustomerResponse>> searchByEmail(@RequestParam String email) {
        return ResponseEntity.ok(service.searchByEmail(email));
    }

    /**
     * Search by phone
     */
    @GetMapping("/search/phone")
    public ResponseEntity<List<CustomerResponse>> searchByPhone(@RequestParam String phone) {
        return ResponseEntity.ok(service.searchByPhone(phone));
    }

    // ==================== Favorites Management ====================

    /**
     * Add property to favorites
     */
    @PostMapping("/{customerId}/favorites/{propertyId}")
    public ResponseEntity<Map<String, String>> addFavorite(
            @PathVariable Long customerId,
            @PathVariable Long propertyId) {
        service.addFavoriteProperty(customerId, propertyId);
        return ResponseEntity.ok(Map.of("message", "Property added to favorites"));
    }

    /**
     * Remove property from favorites
     */
    @DeleteMapping("/{customerId}/favorites/{propertyId}")
    public ResponseEntity<Map<String, String>> removeFavorite(
            @PathVariable Long customerId,
            @PathVariable Long propertyId) {
        service.removeFavoriteProperty(customerId, propertyId);
        return ResponseEntity.ok(Map.of("message", "Property removed from favorites"));
    }

    /**
     * Get customer's favorite properties
     */
    @GetMapping("/{customerId}/favorites")
    public ResponseEntity<List<Long>> getFavorites(@PathVariable Long customerId) {
        return ResponseEntity.ok(service.getFavoriteProperties(customerId));
    }

    /**
     * Add property to viewing history
     */
    @PostMapping("/{customerId}/viewing-history/{propertyId}")
    public ResponseEntity<Map<String, String>> addToViewingHistory(
            @PathVariable Long customerId,
            @PathVariable Long propertyId) {
        service.addViewingHistory(customerId, propertyId);
        return ResponseEntity.ok(Map.of("message", "Property added to viewing history"));
    }

    // ==================== Account Management (Admin endpoints) ====================

    /**
     * Activate customer account
     */
    @PostMapping("/{id}/activate")
    public ResponseEntity<Map<String, String>> activateAccount(@PathVariable Long id) {
        service.activateAccount(id);
        return ResponseEntity.ok(Map.of("message", "Account activated successfully"));
    }

    /**
     * Deactivate customer account
     */
    @PostMapping("/{id}/deactivate")
    public ResponseEntity<Map<String, String>> deactivateAccount(@PathVariable Long id) {
        service.deactivateAccount(id);
        return ResponseEntity.ok(Map.of("message", "Account deactivated successfully"));
    }

    /**
     * Block customer account
     */
    @PostMapping("/{id}/block")
    public ResponseEntity<Map<String, String>> blockAccount(@PathVariable Long id) {
        service.blockAccount(id);
        return ResponseEntity.ok(Map.of("message", "Account blocked successfully"));
    }

    /**
     * Verify customer KYC
     */
    @PostMapping("/{id}/verify-kyc")
    public ResponseEntity<Map<String, String>> verifyKyc(@PathVariable Long id) {
        service.verifyKyc(id);
        return ResponseEntity.ok(Map.of("message", "KYC verified successfully"));
    }

    // ==================== Current User Operations ====================

    /**
     * Get current logged-in customer profile
     */
    @GetMapping("/me")
    public ResponseEntity<CustomerResponse> getCurrentCustomer() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        
        // Find customer by email and return
        List<CustomerResponse> customers = service.searchByEmail(email);
        if (customers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(customers.get(0));
    }

    /**
     * Update current customer's profile
     */
    @PutMapping("/me")
    public ResponseEntity<CustomerResponse> updateMyProfile(@Valid @RequestBody UpdateProfileRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        
        List<CustomerResponse> customers = service.searchByEmail(email);
        if (customers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Long customerId = customers.get(0).getId();
        CustomerResponse updated = service.updateProfile(customerId, request);
        return ResponseEntity.ok(updated);
    }

    /**
     * Change current customer's password
     */
    @PostMapping("/me/change-password")
    public ResponseEntity<Map<String, String>> changeMyPassword(@Valid @RequestBody ChangePasswordRequest request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        
        List<CustomerResponse> customers = service.searchByEmail(email);
        if (customers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Long customerId = customers.get(0).getId();
        service.changePassword(customerId, request);
        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }
}

