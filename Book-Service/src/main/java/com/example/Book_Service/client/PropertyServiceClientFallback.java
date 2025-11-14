package com.example.Book_Service.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class PropertyServiceClientFallback implements PropertyServiceClient {

    private static final Logger log = LoggerFactory.getLogger(PropertyServiceClientFallback.class);

    @Override
    public PropertyDTO getPropertyById(Long id, String token) {
        log.warn("Property service is unavailable. Returning fallback for property ID: {}", id);
        return new PropertyDTO(id, "Property Unavailable", "Property service is currently unavailable", 0.0, "Unknown", "UNAVAILABLE", null);
    }

    @Override
    public Boolean propertyExists(Long id, String token) {
        log.warn("Property service is unavailable. Cannot verify property existence for ID: {}", id);
        return false;
    }
}