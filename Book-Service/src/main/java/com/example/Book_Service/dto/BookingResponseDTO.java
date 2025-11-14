package com.example.Book_Service.dto;

import com.example.Book_Service.entity.Booking;

import java.time.LocalDateTime;

public record BookingResponseDTO(
        Long id,
        Long propertyId,
        Long customerId,
        Long agentId,
        LocalDateTime bookingDateTime,
        Booking.BookingStatus status,
        Booking.BookingType bookingType,
        String notes,
        Integer durationMinutes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        String cancelledReason,
        LocalDateTime cancelledAt
) {
    public static BookingResponseDTO fromEntity(Booking booking) {
        return new BookingResponseDTO(
                booking.getId(),
                booking.getPropertyId(),
                booking.getCustomerId(),
                booking.getAgentId(),
                booking.getBookingDateTime(),
                booking.getStatus(),
                booking.getBookingType(),
                booking.getNotes(),
                booking.getDurationMinutes(),
                booking.getCreatedAt(),
                booking.getUpdatedAt(),
                booking.getCancelledReason(),
                booking.getCancelledAt()
        );
    }
}