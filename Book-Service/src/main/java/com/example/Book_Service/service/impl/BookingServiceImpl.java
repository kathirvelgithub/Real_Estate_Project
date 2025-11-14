package com.example.Book_Service.service.impl;

import com.example.Book_Service.client.CustomerServiceClient;
import com.example.Book_Service.client.PropertyServiceClient;
import com.example.Book_Service.dto.BookingRequestDTO;
import com.example.Book_Service.dto.BookingResponseDTO;
import com.example.Book_Service.dto.BookingUpdateDTO;
import com.example.Book_Service.entity.Booking;
import com.example.Book_Service.exception.BookingNotFoundException;
import com.example.Book_Service.exception.BookingConflictException;
import com.example.Book_Service.exception.InvalidBookingException;
import com.example.Book_Service.repository.BookingRepository;
import com.example.Book_Service.service.BookingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private static final Logger log = LoggerFactory.getLogger(BookingServiceImpl.class);

    private final BookingRepository bookingRepository;
    private final PropertyServiceClient propertyServiceClient;
    private final CustomerServiceClient customerServiceClient;

    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository,
                            PropertyServiceClient propertyServiceClient,
                            CustomerServiceClient customerServiceClient) {
        this.bookingRepository = bookingRepository;
        this.propertyServiceClient = propertyServiceClient;
        this.customerServiceClient = customerServiceClient;
    }

    @Override
    public BookingResponseDTO createBooking(BookingRequestDTO bookingRequest, String authToken) {
        log.info("Creating booking for property {} by customer {}", bookingRequest.propertyId(), bookingRequest.customerId());

        // Validate property exists
        Boolean propertyExists = propertyServiceClient.propertyExists(bookingRequest.propertyId(), authToken);
        if (!propertyExists) {
            throw new InvalidBookingException("Property with ID " + bookingRequest.propertyId() + " does not exist");
        }

        // Validate customer exists
        Boolean customerExists = customerServiceClient.customerExists(bookingRequest.customerId(), authToken);
        if (!customerExists) {
            throw new InvalidBookingException("Customer with ID " + bookingRequest.customerId() + " does not exist");
        }

        // Check for conflicting bookings
        LocalDateTime endTime = bookingRequest.bookingDateTime().plusMinutes(bookingRequest.durationMinutes());
        if (hasConflictingBookings(bookingRequest.propertyId(), bookingRequest.bookingDateTime(), endTime)) {
            throw new BookingConflictException("There is already a booking for this property at the requested time");
        }

        // Create booking entity
        Booking booking = new Booking();
        booking.setPropertyId(bookingRequest.propertyId());
        booking.setCustomerId(bookingRequest.customerId());
        booking.setAgentId(bookingRequest.agentId());
        booking.setBookingDateTime(bookingRequest.bookingDateTime());
        booking.setBookingType(bookingRequest.bookingType());
        booking.setNotes(bookingRequest.notes());
        booking.setDurationMinutes(bookingRequest.durationMinutes());
        booking.setStatus(Booking.BookingStatus.PENDING);

        Booking savedBooking = bookingRepository.save(booking);
        log.info("Booking created successfully with ID: {}", savedBooking.getId());

        return BookingResponseDTO.fromEntity(savedBooking);
    }

    @Override
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingById(Long id) {
        log.info("Fetching booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with ID: " + id));
        return BookingResponseDTO.fromEntity(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getAllBookings(Pageable pageable) {
        log.info("Fetching all bookings with pagination");
        return bookingRepository.findAll(pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getBookingsByCustomer(Long customerId, Pageable pageable) {
        log.info("Fetching bookings for customer ID: {}", customerId);
        return bookingRepository.findByCustomerId(customerId, pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getBookingsByProperty(Long propertyId, Pageable pageable) {
        log.info("Fetching bookings for property ID: {}", propertyId);
        return bookingRepository.findByPropertyId(propertyId, pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getBookingsByAgent(Long agentId, Pageable pageable) {
        log.info("Fetching bookings for agent ID: {}", agentId);
        return bookingRepository.findByAgentId(agentId, pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getBookingsByStatus(Booking.BookingStatus status, Pageable pageable) {
        log.info("Fetching bookings with status: {}", status);
        return bookingRepository.findByStatus(status, pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookingResponseDTO> getBookingsByType(Booking.BookingType bookingType, Pageable pageable) {
        log.info("Fetching bookings with type: {}", bookingType);
        return bookingRepository.findByBookingType(bookingType, pageable)
                .map(BookingResponseDTO::fromEntity);
    }

    @Override
    public BookingResponseDTO updateBooking(Long id, BookingUpdateDTO updateDTO) {
        log.info("Updating booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with ID: " + id));

        if (updateDTO.status() != null) {
            booking.setStatus(updateDTO.status());
            if (updateDTO.status() == Booking.BookingStatus.CANCELLED) {
                booking.setCancelledAt(LocalDateTime.now());
                booking.setCancelledReason(updateDTO.cancelledReason());
            }
        }

        if (updateDTO.notes() != null) {
            booking.setNotes(updateDTO.notes());
        }

        Booking updatedBooking = bookingRepository.save(booking);
        log.info("Booking updated successfully with ID: {}", updatedBooking.getId());

        return BookingResponseDTO.fromEntity(updatedBooking);
    }

    @Override
    public BookingResponseDTO updateBookingStatus(Long id, Booking.BookingStatus status) {
        log.info("Updating booking status for ID: {} to {}", id, status);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with ID: " + id));

        booking.setStatus(status);
        if (status == Booking.BookingStatus.CANCELLED) {
            booking.setCancelledAt(LocalDateTime.now());
        }

        Booking updatedBooking = bookingRepository.save(booking);
        return BookingResponseDTO.fromEntity(updatedBooking);
    }

    @Override
    public BookingResponseDTO cancelBooking(Long id, String reason) {
        log.info("Cancelling booking with ID: {}", id);
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found with ID: " + id));

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.setCancelledAt(LocalDateTime.now());
        booking.setCancelledReason(reason);

        Booking cancelledBooking = bookingRepository.save(booking);
        log.info("Booking cancelled successfully with ID: {}", cancelledBooking.getId());

        return BookingResponseDTO.fromEntity(cancelledBooking);
    }

    @Override
    public void deleteBooking(Long id) {
        log.info("Deleting booking with ID: {}", id);
        if (!bookingRepository.existsById(id)) {
            throw new BookingNotFoundException("Booking not found with ID: " + id);
        }
        bookingRepository.deleteById(id);
        log.info("Booking deleted successfully with ID: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getBookingsBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Fetching bookings between {} and {}", startDate, endDate);
        return bookingRepository.findBookingsBetweenDates(startDate, endDate)
                .stream()
                .map(BookingResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getCustomerBookingsBetweenDates(Long customerId, LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Fetching bookings for customer {} between {} and {}", customerId, startDate, endDate);
        return bookingRepository.findByCustomerIdBetweenDates(customerId, startDate, endDate)
                .stream()
                .map(BookingResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getAgentBookingsBetweenDates(Long agentId, LocalDateTime startDate, LocalDateTime endDate) {
        log.info("Fetching bookings for agent {} between {} and {}", agentId, startDate, endDate);
        return bookingRepository.findByAgentIdBetweenDates(agentId, startDate, endDate)
                .stream()
                .map(BookingResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getUpcomingBookings() {
        log.info("Fetching upcoming bookings");
        return bookingRepository.findUpcomingBookings(LocalDateTime.now())
                .stream()
                .map(BookingResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getRecentBookings() {
        log.info("Fetching recent bookings");
        LocalDateTime since = LocalDateTime.now().minusDays(7); // Last 7 days
        return bookingRepository.findRecentBookings(since)
                .stream()
                .map(BookingResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasConflictingBookings(Long propertyId, LocalDateTime startTime, LocalDateTime endTime) {
        log.info("Checking for conflicting bookings for property {} between {} and {}", propertyId, startTime, endTime);
        List<Booking> conflictingBookings = bookingRepository.findConflictingBookings(propertyId, startTime, endTime);
        return !conflictingBookings.isEmpty();
    }

    @Override
    @Transactional(readOnly = true)
    public long getBookingCountByStatus(Booking.BookingStatus status) {
        return bookingRepository.countByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public long getBookingCountByCustomer(Long customerId) {
        return bookingRepository.countByCustomerId(customerId);
    }

    @Override
    @Transactional(readOnly = true)
    public long getBookingCountByProperty(Long propertyId) {
        return bookingRepository.countByPropertyId(propertyId);
    }
}