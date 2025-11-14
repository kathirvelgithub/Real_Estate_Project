package com.example.Customer_Service.repository;

import com.example.Customer_Service.enums.CustomerStatus;
import com.example.Customer_Service.enums.CustomerType;
import com.example.Customer_Service.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByEmail(String email);

    Optional<Customer> findByEmail(String email);

    // Search methods
    List<Customer> findByNameContainingIgnoreCase(String name);

    List<Customer> findByEmailContainingIgnoreCase(String email);

    List<Customer> findByPhoneContaining(String phone);

    // Filter by type and status
    List<Customer> findByCustomerType(CustomerType customerType);

    List<Customer> findByStatus(CustomerStatus status);

    Page<Customer> findByStatus(CustomerStatus status, Pageable pageable);

    Page<Customer> findByCustomerType(CustomerType customerType, Pageable pageable);

    // Combined search
    @Query("SELECT c FROM Customer c WHERE " +
           "LOWER(c.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(c.email) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "c.phone LIKE CONCAT('%', :searchTerm, '%')")
    Page<Customer> searchCustomers(@Param("searchTerm") String searchTerm, Pageable pageable);

    // Filter by multiple criteria
    @Query("SELECT c FROM Customer c WHERE " +
           "(:customerType IS NULL OR c.customerType = :customerType) AND " +
           "(:status IS NULL OR c.status = :status)")
    Page<Customer> findByFilters(@Param("customerType") CustomerType customerType,
                                  @Param("status") CustomerStatus status,
                                  Pageable pageable);
}

