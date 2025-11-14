package com.example.Book_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "customer-service", fallback = CustomerServiceClientFallback.class)
public interface CustomerServiceClient {

    @GetMapping("/api/customers/{id}")
    CustomerDTO getCustomerById(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    @GetMapping("/api/customers/{id}/exists")
    Boolean customerExists(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    record CustomerDTO(
            Long id,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            String status
    ) {}
}