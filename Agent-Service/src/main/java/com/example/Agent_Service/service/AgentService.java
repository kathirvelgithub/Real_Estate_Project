package com.example.Agent_Service.service;

import com.example.Agent_Service.dto.AgentRequest;
import com.example.Agent_Service.dto.AgentResponse;
import com.example.Agent_Service.entity.Agent;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

/**
 * Service interface for Agent operations
 */
public interface AgentService {

    /**
     * Create a new agent
     */
    AgentResponse createAgent(AgentRequest request);

    /**
     * Get agent by ID
     */
    AgentResponse getAgentById(Long id);

    /**
     * Update existing agent
     */
    AgentResponse updateAgent(Long id, AgentRequest request);

    /**
     * Delete agent (soft delete by changing status)
     */
    void deleteAgent(Long id);

    /**
     * Get all agents with pagination
     */
    Page<AgentResponse> getAllAgents(Pageable pageable);

    /**
     * Search agents by various criteria
     */
    Page<AgentResponse> searchAgents(String searchTerm, Pageable pageable);

    /**
     * Find agents by agency
     */
    List<AgentResponse> getAgentsByAgency(String agency);

    /**
     * Find agents by specialization
     */
    List<AgentResponse> getAgentsBySpecialization(String specialization);

    /**
     * Find agents by city
     */
    List<AgentResponse> getAgentsByCity(String city);

    /**
     * Find available agents
     */
    List<AgentResponse> getAvailableAgents();

    /**
     * Find top-rated agents
     */
    Page<AgentResponse> getTopRatedAgents(Pageable pageable);

    /**
     * Find agents by minimum rating
     */
    List<AgentResponse> getAgentsByMinRating(BigDecimal minRating);

    /**
     * Find agents by service area
     */
    List<AgentResponse> getAgentsByServiceArea(String area);

    /**
     * Update agent status
     */
    AgentResponse updateAgentStatus(Long id, Agent.AgentStatus status);

    /**
     * Update agent availability
     */
    AgentResponse updateAgentAvailability(Long id, Boolean available);

    /**
     * Update agent rating (typically called by review system)
     */
    AgentResponse updateAgentRating(Long id, BigDecimal newRating, Integer totalReviews);

    /**
     * Increment properties sold count
     */
    AgentResponse incrementPropertiesSold(Long id);

    /**
     * Update active listings count
     */
    AgentResponse updateActiveListings(Long id, Integer count);

    /**
     * Check if email is already taken
     */
    boolean isEmailTaken(String email);

    /**
     * Check if license number is already taken
     */
    boolean isLicenseNumberTaken(String licenseNumber);
}