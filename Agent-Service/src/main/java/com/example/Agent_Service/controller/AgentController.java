package com.example.Agent_Service.controller;

import com.example.Agent_Service.dto.AgentRequest;
import com.example.Agent_Service.dto.AgentResponse;
import com.example.Agent_Service.entity.Agent;
import com.example.Agent_Service.service.AgentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST Controller for Agent operations
 */
@RestController
@RequestMapping("/api/agents")
@RequiredArgsConstructor
public class AgentController {

    private final AgentService agentService;

    /**
     * Create a new agent
     * POST /api/agents
     */
    @PostMapping
    public ResponseEntity<AgentResponse> createAgent(@Valid @RequestBody AgentRequest request) {
        AgentResponse response = agentService.createAgent(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get agent by ID
     * GET /api/agents/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<AgentResponse> getAgentById(@PathVariable Long id) {
        AgentResponse response = agentService.getAgentById(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Update existing agent
     * PUT /api/agents/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<AgentResponse> updateAgent(
            @PathVariable Long id,
            @Valid @RequestBody AgentRequest request) {
        AgentResponse response = agentService.updateAgent(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete agent (soft delete)
     * DELETE /api/agents/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAgent(@PathVariable Long id) {
        agentService.deleteAgent(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get all agents with pagination and sorting
     * GET /api/agents?page=0&size=20&sort=createdAt,desc
     */
    @GetMapping
    public ResponseEntity<Page<AgentResponse>> getAllAgents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<AgentResponse> agents = agentService.getAllAgents(pageable);
        return ResponseEntity.ok(agents);
    }

    /**
     * Search agents by various criteria
     * GET /api/agents/search?q=john&page=0&size=10
     */
    @GetMapping("/search")
    public ResponseEntity<Page<AgentResponse>> searchAgents(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "rating") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDirection) {

        Sort.Direction direction = sortDirection.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<AgentResponse> agents = agentService.searchAgents(q, pageable);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get agents by agency
     * GET /api/agents/by-agency/{agency}
     */
    @GetMapping("/by-agency/{agency}")
    public ResponseEntity<List<AgentResponse>> getAgentsByAgency(@PathVariable String agency) {
        List<AgentResponse> agents = agentService.getAgentsByAgency(agency);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get agents by specialization
     * GET /api/agents/by-specialization/{specialization}
     */
    @GetMapping("/by-specialization/{specialization}")
    public ResponseEntity<List<AgentResponse>> getAgentsBySpecialization(@PathVariable String specialization) {
        List<AgentResponse> agents = agentService.getAgentsBySpecialization(specialization);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get agents by city
     * GET /api/agents/by-city/{city}
     */
    @GetMapping("/by-city/{city}")
    public ResponseEntity<List<AgentResponse>> getAgentsByCity(@PathVariable String city) {
        List<AgentResponse> agents = agentService.getAgentsByCity(city);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get agents by service area
     * GET /api/agents/by-service-area/{area}
     */
    @GetMapping("/by-service-area/{area}")
    public ResponseEntity<List<AgentResponse>> getAgentsByServiceArea(@PathVariable String area) {
        List<AgentResponse> agents = agentService.getAgentsByServiceArea(area);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get available agents
     * GET /api/agents/available
     */
    @GetMapping("/available")
    public ResponseEntity<List<AgentResponse>> getAvailableAgents() {
        List<AgentResponse> agents = agentService.getAvailableAgents();
        return ResponseEntity.ok(agents);
    }

    /**
     * Get top-rated agents
     * GET /api/agents/top-rated?page=0&size=10
     */
    @GetMapping("/top-rated")
    public ResponseEntity<Page<AgentResponse>> getTopRatedAgents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<AgentResponse> agents = agentService.getTopRatedAgents(pageable);
        return ResponseEntity.ok(agents);
    }

    /**
     * Get agents by minimum rating
     * GET /api/agents/min-rating/{rating}
     */
    @GetMapping("/min-rating/{rating}")
    public ResponseEntity<List<AgentResponse>> getAgentsByMinRating(@PathVariable BigDecimal rating) {
        List<AgentResponse> agents = agentService.getAgentsByMinRating(rating);
        return ResponseEntity.ok(agents);
    }

    /**
     * Update agent status
     * PATCH /api/agents/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<AgentResponse> updateAgentStatus(
            @PathVariable Long id,
            @RequestParam Agent.AgentStatus status) {
        AgentResponse response = agentService.updateAgentStatus(id, status);
        return ResponseEntity.ok(response);
    }

    /**
     * Update agent availability
     * PATCH /api/agents/{id}/availability
     */
    @PatchMapping("/{id}/availability")
    public ResponseEntity<AgentResponse> updateAgentAvailability(
            @PathVariable Long id,
            @RequestParam Boolean available) {
        AgentResponse response = agentService.updateAgentAvailability(id, available);
        return ResponseEntity.ok(response);
    }

    /**
     * Update agent rating (typically called by review system)
     * PATCH /api/agents/{id}/rating
     */
    @PatchMapping("/{id}/rating")
    public ResponseEntity<AgentResponse> updateAgentRating(
            @PathVariable Long id,
            @RequestParam BigDecimal rating,
            @RequestParam Integer totalReviews) {
        AgentResponse response = agentService.updateAgentRating(id, rating, totalReviews);
        return ResponseEntity.ok(response);
    }

    /**
     * Increment properties sold count
     * PATCH /api/agents/{id}/properties-sold/increment
     */
    @PatchMapping("/{id}/properties-sold/increment")
    public ResponseEntity<AgentResponse> incrementPropertiesSold(@PathVariable Long id) {
        AgentResponse response = agentService.incrementPropertiesSold(id);
        return ResponseEntity.ok(response);
    }

    /**
     * Update active listings count
     * PATCH /api/agents/{id}/active-listings
     */
    @PatchMapping("/{id}/active-listings")
    public ResponseEntity<AgentResponse> updateActiveListings(
            @PathVariable Long id,
            @RequestParam Integer count) {
        AgentResponse response = agentService.updateActiveListings(id, count);
        return ResponseEntity.ok(response);
    }

    /**
     * Check if email is available
     * GET /api/agents/check-email/{email}
     */
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> checkEmailAvailability(@PathVariable String email) {
        boolean isAvailable = !agentService.isEmailTaken(email);
        return ResponseEntity.ok(isAvailable);
    }

    /**
     * Check if license number is available
     * GET /api/agents/check-license/{licenseNumber}
     */
    @GetMapping("/check-license/{licenseNumber}")
    public ResponseEntity<Boolean> checkLicenseAvailability(@PathVariable String licenseNumber) {
        boolean isAvailable = !agentService.isLicenseNumberTaken(licenseNumber);
        return ResponseEntity.ok(isAvailable);
    }
}