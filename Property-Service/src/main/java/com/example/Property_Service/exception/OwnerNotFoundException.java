package com.example.Property_Service.exception;

public class OwnerNotFoundException extends RuntimeException {
    
    public OwnerNotFoundException(Long ownerId) {
        super("Owner/Customer not found with id: " + ownerId);
    }
    
    public OwnerNotFoundException(String message) {
        super(message);
    }
}
