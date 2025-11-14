package com.example.Property_Service.exception;

public class PropertyNotFoundException extends RuntimeException {
    
    public PropertyNotFoundException(Long id) {
        super("Property not found with id: " + id);
    }
    
    public PropertyNotFoundException(String message) {
        super(message);
    }
}
