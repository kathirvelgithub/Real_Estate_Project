package com.example.Property_Service.client;

import com.example.Property_Service.dto.CustomerResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class CustomerServiceClientFallback implements CustomerServiceClient {
    
    private static final Logger log = LoggerFactory.getLogger(CustomerServiceClientFallback.class);

    @Override
    public CustomerResponse getCustomer(Long id) {
        log.warn("Fallback: Customer service is unavailable for customer id: {}", id);
        // Return null or default response when Customer service is down
        return null;
    }
}
