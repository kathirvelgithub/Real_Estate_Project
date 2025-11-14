package com.example.Book_Service.repository;

import com.example.Book_Service.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Find bookings by customer ID
    Page<Booking> findByCustomerId(Long customerId, Pageable pageable);

    // Find bookings by property ID
    Page<Booking> findByPropertyId(Long propertyId, Pageable pageable);

    // Find bookings by agent ID
    Page<Booking> findByAgentId(Long agentId, Pageable pageable);

    // Find bookings by status
    Page<Booking> findByStatus(Booking.BookingStatus status, Pageable pageable);

    // Find bookings by booking type
    Page<Booking> findByBookingType(Booking.BookingType bookingType, Pageable pageable);

    // Find bookings by customer and status
    List<Booking> findByCustomerIdAndStatus(Long customerId, Booking.BookingStatus status);

    // Find bookings by property and status
    List<Booking> findByPropertyIdAndStatus(Long propertyId, Booking.BookingStatus status);

    // Find bookings by agent and status
    List<Booking> findByAgentIdAndStatus(Long agentId, Booking.BookingStatus status);

    // Find bookings within date range
    @Query("SELECT b FROM Booking b WHERE b.bookingDateTime BETWEEN :startDate AND :endDate")
    List<Booking> findBookingsBetweenDates(@Param("startDate") LocalDateTime startDate, 
                                         @Param("endDate") LocalDateTime endDate);

    // Find bookings by customer within date range
    @Query("SELECT b FROM Booking b WHERE b.customerId = :customerId AND b.bookingDateTime BETWEEN :startDate AND :endDate")
    List<Booking> findByCustomerIdBetweenDates(@Param("customerId") Long customerId,
                                             @Param("startDate") LocalDateTime startDate,
                                             @Param("endDate") LocalDateTime endDate);

    // Find bookings by agent within date range
    @Query("SELECT b FROM Booking b WHERE b.agentId = :agentId AND b.bookingDateTime BETWEEN :startDate AND :endDate")
    List<Booking> findByAgentIdBetweenDates(@Param("agentId") Long agentId,
                                          @Param("startDate") LocalDateTime startDate,
                                          @Param("endDate") LocalDateTime endDate);

    // Check for conflicting bookings
    @Query("SELECT b FROM Booking b WHERE b.propertyId = :propertyId AND b.status IN ('PENDING', 'CONFIRMED') " +
           "AND ((b.bookingDateTime <= :endTime AND :startTime <= b.bookingDateTime) OR " +
           "(b.bookingDateTime <= :startTime AND :endTime <= b.bookingDateTime))")
    List<Booking> findConflictingBookings(@Param("propertyId") Long propertyId,
                                        @Param("startTime") LocalDateTime startTime,
                                        @Param("endTime") LocalDateTime endTime);

    // Count bookings by status
    long countByStatus(Booking.BookingStatus status);

    // Count bookings by customer
    long countByCustomerId(Long customerId);

    // Count bookings by property
    long countByPropertyId(Long propertyId);

    // Find upcoming bookings
    @Query("SELECT b FROM Booking b WHERE b.bookingDateTime > :now AND b.status IN ('PENDING', 'CONFIRMED') ORDER BY b.bookingDateTime ASC")
    List<Booking> findUpcomingBookings(@Param("now") LocalDateTime now);

    // Find recent bookings
    @Query("SELECT b FROM Booking b WHERE b.createdAt > :since ORDER BY b.createdAt DESC")
    List<Booking> findRecentBookings(@Param("since") LocalDateTime since);
}