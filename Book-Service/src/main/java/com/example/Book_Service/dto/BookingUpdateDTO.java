package com.example.Book_Service.dto;

import com.example.Book_Service.entity.Booking;
import jakarta.validation.constraints.Size;

public record BookingUpdateDTO(
        Booking.BookingStatus status,
        
        @Size(max = 1000, message = "Notes cannot exceed 1000 characters")
        String notes,
        
        @Size(max = 500, message = "Cancellation reason cannot exceed 500 characters")
        String cancelledReason
) {
}