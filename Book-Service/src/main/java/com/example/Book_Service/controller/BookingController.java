package com.example.Book_Service.controller;

import com.example.Book_Service.dto.BookingRequestDTO;
import com.example.Book_Service.dto.BookingResponseDTO;
import com.example.Book_Service.dto.BookingUpdateDTO;
import com.example.Book_Service.entity.Booking;
import com.example.Book_Service.service.BookingService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private static final Logger log = LoggerFactory.getLogger(BookingController.class);

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponseDTO> createBooking(
            @Valid @RequestBody BookingRequestDTO bookingRequest,
            @RequestHeader("Authorization") String authToken) {
        log.info("Creating new booking for property {} by customer {}", 
                bookingRequest.propertyId(), bookingRequest.customerId());
        BookingResponseDTO createdBooking = bookingService.createBooking(bookingRequest, authToken);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBooking);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> getBookingById(@PathVariable Long id) {
        log.info("Fetching booking with ID: {}", id);
        BookingResponseDTO booking = bookingService.getBookingById(id);
        return ResponseEntity.ok(booking);
    }

    @GetMapping
    public ResponseEntity<Page<BookingResponseDTO>> getAllBookings(Pageable pageable) {
        log.info("Fetching all bookings with pagination");
        Page<BookingResponseDTO> bookings = bookingService.getAllBookings(pageable);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<Page<BookingResponseDTO>> getBookingsByCustomer(
            @PathVariable Long customerId, Pageable pageable) {
        log.info("Fetching bookings for customer ID: {}", customerId);
        Page<BookingResponseDTO> bookings = bookingService.getBookingsByCustomer(customerId, pageable);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/property/{propertyId}")
    public ResponseEntity<Page<BookingResponseDTO>> getBookingsByProperty(
            @PathVariable Long propertyId, Pageable pageable) {
        log.info("Fetching bookings for property ID: {}", propertyId);
        Page<BookingResponseDTO> bookings = bookingService.getBookingsByProperty(propertyId, pageable);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/agent/{agentId}")
    public ResponseEntity<Page<BookingResponseDTO>> getBookingsByAgent(
            @PathVariable Long agentId, Pageable pageable) {
        log.info("Fetching bookings for agent ID: {}", agentId);
        Page<BookingResponseDTO> bookings = bookingService.getBookingsByAgent(agentId, pageable);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<BookingResponseDTO>> getBookingsByStatus(
            @PathVariable Booking.BookingStatus status, Pageable pageable) {
        log.info("Fetching bookings with status: {}", status);
        Page<BookingResponseDTO> bookings = bookingService.getBookingsByStatus(status, pageable);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/type/{bookingType}")
    public ResponseEntity<Page<BookingResponseDTO>> getBookingsByType(
            @PathVariable Booking.BookingType bookingType, Pageable pageable) {
        log.info("Fetching bookings with type: {}", bookingType);
        Page<BookingResponseDTO> bookings = bookingService.getBookingsByType(bookingType, pageable);
        return ResponseEntity.ok(bookings);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingResponseDTO> updateBooking(
            @PathVariable Long id, @Valid @RequestBody BookingUpdateDTO updateDTO) {
        log.info("Updating booking with ID: {}", id);
        BookingResponseDTO updatedBooking = bookingService.updateBooking(id, updateDTO);
        return ResponseEntity.ok(updatedBooking);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<BookingResponseDTO> updateBookingStatus(
            @PathVariable Long id, @RequestParam Booking.BookingStatus status) {
        log.info("Updating booking status for ID: {} to {}", id, status);
        BookingResponseDTO updatedBooking = bookingService.updateBookingStatus(id, status);
        return ResponseEntity.ok(updatedBooking);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<BookingResponseDTO> cancelBooking(
            @PathVariable Long id, @RequestParam(required = false) String reason) {
        log.info("Cancelling booking with ID: {}", id);
        BookingResponseDTO cancelledBooking = bookingService.cancelBooking(id, reason);
        return ResponseEntity.ok(cancelledBooking);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking(@PathVariable Long id) {
        log.info("Deleting booking with ID: {}", id);
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<BookingResponseDTO>> getBookingsBetweenDates(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("Fetching bookings between {} and {}", startDate, endDate);
        List<BookingResponseDTO> bookings = bookingService.getBookingsBetweenDates(startDate, endDate);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/customer/{customerId}/date-range")
    public ResponseEntity<List<BookingResponseDTO>> getCustomerBookingsBetweenDates(
            @PathVariable Long customerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("Fetching bookings for customer {} between {} and {}", customerId, startDate, endDate);
        List<BookingResponseDTO> bookings = bookingService.getCustomerBookingsBetweenDates(customerId, startDate, endDate);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/agent/{agentId}/date-range")
    public ResponseEntity<List<BookingResponseDTO>> getAgentBookingsBetweenDates(
            @PathVariable Long agentId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        log.info("Fetching bookings for agent {} between {} and {}", agentId, startDate, endDate);
        List<BookingResponseDTO> bookings = bookingService.getAgentBookingsBetweenDates(agentId, startDate, endDate);
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<BookingResponseDTO>> getUpcomingBookings() {
        log.info("Fetching upcoming bookings");
        List<BookingResponseDTO> bookings = bookingService.getUpcomingBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/recent")
    public ResponseEntity<List<BookingResponseDTO>> getRecentBookings() {
        log.info("Fetching recent bookings");
        List<BookingResponseDTO> bookings = bookingService.getRecentBookings();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/property/{propertyId}/conflicts")
    public ResponseEntity<Boolean> checkBookingConflicts(
            @PathVariable Long propertyId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startTime,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endTime) {
        log.info("Checking for booking conflicts for property {} between {} and {}", propertyId, startTime, endTime);
        boolean hasConflicts = bookingService.hasConflictingBookings(propertyId, startTime, endTime);
        return ResponseEntity.ok(hasConflicts);
    }

    @GetMapping("/stats/count-by-status/{status}")
    public ResponseEntity<Long> getBookingCountByStatus(@PathVariable Booking.BookingStatus status) {
        log.info("Getting booking count for status: {}", status);
        long count = bookingService.getBookingCountByStatus(status);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/stats/count-by-customer/{customerId}")
    public ResponseEntity<Long> getBookingCountByCustomer(@PathVariable Long customerId) {
        log.info("Getting booking count for customer: {}", customerId);
        long count = bookingService.getBookingCountByCustomer(customerId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/stats/count-by-property/{propertyId}")
    public ResponseEntity<Long> getBookingCountByProperty(@PathVariable Long propertyId) {
        log.info("Getting booking count for property: {}", propertyId);
        long count = bookingService.getBookingCountByProperty(propertyId);
        return ResponseEntity.ok(count);
    }
}