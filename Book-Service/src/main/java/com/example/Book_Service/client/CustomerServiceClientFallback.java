package com.example.Book_Service.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomerServiceClientFallback implements CustomerServiceClient {

    private static final Logger log = LoggerFactory.getLogger(CustomerServiceClientFallback.class);

    @Override
    public CustomerDTO getCustomerById(Long id, String token) {
        log.warn("Customer service is unavailable. Returning fallback for customer ID: {}", id);
        return new CustomerDTO(id, "Unknown", "Customer", "unavailable@example.com", "000-000-0000", "UNAVAILABLE");
    }

    @Override
    public Boolean customerExists(Long id, String token) {
        log.warn("Customer service is unavailable. Cannot verify customer existence for ID: {}", id);
        return false;
    }
}