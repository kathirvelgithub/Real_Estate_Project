package com.example.Book_Service.dto;

import com.example.Book_Service.entity.Booking;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record BookingRequestDTO(
        @NotNull(message = "Property ID is required")
        @Positive(message = "Property ID must be positive")
        Long propertyId,

        @NotNull(message = "Customer ID is required")
        @Positive(message = "Customer ID must be positive")
        Long customerId,

        @Positive(message = "Agent ID must be positive")
        Long agentId,

        @NotNull(message = "Booking date and time is required")
        @Future(message = "Booking date must be in the future")
        LocalDateTime bookingDateTime,

        @NotNull(message = "Booking type is required")
        Booking.BookingType bookingType,

        @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
        String notes,

        @Positive(message = "Duration must be positive")
        Integer durationMinutes
) {
    public BookingRequestDTO {
        if (durationMinutes == null) {
            durationMinutes = 60; // Default 1 hour
        }
    }
}