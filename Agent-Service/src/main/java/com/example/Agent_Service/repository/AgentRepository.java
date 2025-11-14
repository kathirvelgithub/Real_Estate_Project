package com.example.Agent_Service.repository;

import com.example.Agent_Service.entity.Agent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Agent entity operations
 */
@Repository
public interface AgentRepository extends JpaRepository<Agent, Long> {

    // Find by email (for uniqueness check)
    Optional<Agent> findByEmail(String email);

    // Find by license number
    Optional<Agent> findByLicenseNumber(String licenseNumber);

    // Find agents by agency
    List<Agent> findByAgencyContainingIgnoreCase(String agency);

    // Find agents by specialization
    List<Agent> findBySpecializationContainingIgnoreCase(String specialization);

    // Find agents by city
    List<Agent> findByCityContainingIgnoreCase(String city);

    // Find agents by status
    List<Agent> findByStatus(Agent.AgentStatus status);

    // Find available agents
    List<Agent> findByAvailableForNewClientsTrue();

    // Find agents with rating above threshold
    @Query("SELECT a FROM Agent a WHERE a.rating >= :minRating AND a.totalReviews > 0")
    List<Agent> findByRatingGreaterThanEqual(@Param("minRating") BigDecimal minRating);

    // Find top-rated agents
    @Query("SELECT a FROM Agent a WHERE a.totalReviews > 0 ORDER BY a.rating DESC, a.totalReviews DESC")
    Page<Agent> findTopRatedAgents(Pageable pageable);

    // Find most experienced agents
    List<Agent> findByOrderByYearsOfExperienceDesc();

    // Find agents by years of experience range
    List<Agent> findByYearsOfExperienceBetween(Integer minYears, Integer maxYears);

    // Search agents by name, agency, or specialization
    @Query("SELECT a FROM Agent a WHERE " +
           "LOWER(a.firstName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(a.lastName) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(a.agency) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
           "LOWER(a.specialization) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<Agent> searchAgents(@Param("searchTerm") String searchTerm, Pageable pageable);

    // Find agents by service areas (contains check)
    @Query("SELECT a FROM Agent a WHERE LOWER(a.serviceAreas) LIKE LOWER(CONCAT('%', :area, '%'))")
    List<Agent> findByServiceAreasContaining(@Param("area") String area);

    // Count agents by agency
    @Query("SELECT COUNT(a) FROM Agent a WHERE LOWER(a.agency) = LOWER(:agency)")
    Long countByAgency(@Param("agency") String agency);

    // Find agents with active listings
    @Query("SELECT a FROM Agent a WHERE a.activeListings > 0")
    List<Agent> findAgentsWithActiveListings();
}