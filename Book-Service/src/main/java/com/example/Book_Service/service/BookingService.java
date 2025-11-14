package com.example.Book_Service.service;

import com.example.Book_Service.dto.BookingRequestDTO;
import com.example.Book_Service.dto.BookingResponseDTO;
import com.example.Book_Service.dto.BookingUpdateDTO;
import com.example.Book_Service.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingService {

    BookingResponseDTO createBooking(BookingRequestDTO bookingRequest, String authToken);

    BookingResponseDTO getBookingById(Long id);

    Page<BookingResponseDTO> getAllBookings(Pageable pageable);

    Page<BookingResponseDTO> getBookingsByCustomer(Long customerId, Pageable pageable);

    Page<BookingResponseDTO> getBookingsByProperty(Long propertyId, Pageable pageable);

    Page<BookingResponseDTO> getBookingsByAgent(Long agentId, Pageable pageable);

    Page<BookingResponseDTO> getBookingsByStatus(Booking.BookingStatus status, Pageable pageable);

    Page<BookingResponseDTO> getBookingsByType(Booking.BookingType bookingType, Pageable pageable);

    BookingResponseDTO updateBooking(Long id, BookingUpdateDTO updateDTO);

    BookingResponseDTO updateBookingStatus(Long id, Booking.BookingStatus status);

    BookingResponseDTO cancelBooking(Long id, String reason);

    void deleteBooking(Long id);

    List<BookingResponseDTO> getBookingsBetweenDates(LocalDateTime startDate, LocalDateTime endDate);

    List<BookingResponseDTO> getCustomerBookingsBetweenDates(Long customerId, LocalDateTime startDate, LocalDateTime endDate);

    List<BookingResponseDTO> getAgentBookingsBetweenDates(Long agentId, LocalDateTime startDate, LocalDateTime endDate);

    List<BookingResponseDTO> getUpcomingBookings();

    List<BookingResponseDTO> getRecentBookings();

    boolean hasConflictingBookings(Long propertyId, LocalDateTime startTime, LocalDateTime endTime);

    long getBookingCountByStatus(Booking.BookingStatus status);

    long getBookingCountByCustomer(Long customerId);

    long getBookingCountByProperty(Long propertyId);
}