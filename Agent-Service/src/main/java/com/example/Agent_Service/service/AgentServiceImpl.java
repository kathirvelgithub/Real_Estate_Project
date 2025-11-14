package com.example.Agent_Service.service;

import com.example.Agent_Service.dto.AgentRequest;
import com.example.Agent_Service.dto.AgentResponse;
import com.example.Agent_Service.entity.Agent;
import com.example.Agent_Service.repository.AgentRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of AgentService interface
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AgentServiceImpl implements AgentService {

    private static final Logger log = LoggerFactory.getLogger(AgentServiceImpl.class);
    
    private final AgentRepository agentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AgentResponse createAgent(AgentRequest request) {
        log.info("Creating new agent with email: {}", request.getEmail());
        
        // Check if email already exists
        if (agentRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Agent with email " + request.getEmail() + " already exists");
        }
        
        // Check if license number already exists
        if (agentRepository.findByLicenseNumber(request.getLicenseNumber()).isPresent()) {
            throw new IllegalArgumentException("Agent with license number " + request.getLicenseNumber() + " already exists");
        }

        // Encode password if provided
        String encodedPassword = null;
        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            encodedPassword = passwordEncoder.encode(request.getPassword());
        }

        Agent agent = Agent.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .password(encodedPassword)
                .licenseNumber(request.getLicenseNumber())
                .agency(request.getAgency())
                .specialization(request.getSpecialization())
                .biography(request.getBiography())
                .yearsOfExperience(request.getYearsOfExperience() != null ? request.getYearsOfExperience() : 0)
                .website(request.getWebsite())
                .linkedIn(request.getLinkedIn())
                .facebook(request.getFacebook())
                .instagram(request.getInstagram())
                .serviceAreas(request.getServiceAreas())
                .languages(request.getLanguages() != null ? request.getLanguages() : "English")
                .commissionRate(request.getCommissionRate())
                .availableForNewClients(request.getAvailableForNewClients() != null ? request.getAvailableForNewClients() : true)
                .profileImageUrl(request.getProfileImageUrl())
                .coverImageUrl(request.getCoverImageUrl())
                .achievements(request.getAchievements())
                .certifications(request.getCertifications())
                .officeAddress(request.getOfficeAddress())
                .city(request.getCity())
                .state(request.getState())
                .zipCode(request.getZipCode())
                .country(request.getCountry())
                .build();

        Agent savedAgent = agentRepository.save(agent);
        log.info("Agent created successfully with ID: {}", savedAgent.getId());
        
        return AgentResponse.fromEntity(savedAgent);
    }

    @Override
    @Transactional(readOnly = true)
    public AgentResponse getAgentById(Long id) {
        log.info("Fetching agent with ID: {}", id);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        return AgentResponse.fromEntity(agent);
    }

    @Override
    public AgentResponse updateAgent(Long id, AgentRequest request) {
        log.info("Updating agent with ID: {}", id);
        
        Agent existingAgent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));

        // Check if email is being changed and if new email already exists
        if (!existingAgent.getEmail().equals(request.getEmail()) &&
            agentRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Agent with email " + request.getEmail() + " already exists");
        }

        // Check if license number is being changed and if new license already exists
        if (!existingAgent.getLicenseNumber().equals(request.getLicenseNumber()) &&
            agentRepository.findByLicenseNumber(request.getLicenseNumber()).isPresent()) {
            throw new IllegalArgumentException("Agent with license number " + request.getLicenseNumber() + " already exists");
        }

        // Update fields
        existingAgent.setFirstName(request.getFirstName());
        existingAgent.setLastName(request.getLastName());
        existingAgent.setEmail(request.getEmail());
        existingAgent.setPhone(request.getPhone());
        existingAgent.setLicenseNumber(request.getLicenseNumber());
        existingAgent.setAgency(request.getAgency());
        existingAgent.setSpecialization(request.getSpecialization());
        existingAgent.setBiography(request.getBiography());
        existingAgent.setYearsOfExperience(request.getYearsOfExperience());
        existingAgent.setWebsite(request.getWebsite());
        existingAgent.setLinkedIn(request.getLinkedIn());
        existingAgent.setFacebook(request.getFacebook());
        existingAgent.setInstagram(request.getInstagram());
        existingAgent.setServiceAreas(request.getServiceAreas());
        existingAgent.setLanguages(request.getLanguages());
        existingAgent.setCommissionRate(request.getCommissionRate());
        existingAgent.setAvailableForNewClients(request.getAvailableForNewClients());
        existingAgent.setProfileImageUrl(request.getProfileImageUrl());
        existingAgent.setCoverImageUrl(request.getCoverImageUrl());
        existingAgent.setAchievements(request.getAchievements());
        existingAgent.setCertifications(request.getCertifications());
        existingAgent.setOfficeAddress(request.getOfficeAddress());
        existingAgent.setCity(request.getCity());
        existingAgent.setState(request.getState());
        existingAgent.setZipCode(request.getZipCode());
        existingAgent.setCountry(request.getCountry());

        Agent updatedAgent = agentRepository.save(existingAgent);
        log.info("Agent updated successfully with ID: {}", updatedAgent.getId());
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    public void deleteAgent(Long id) {
        log.info("Deleting agent with ID: {}", id);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        // Soft delete by changing status
        agent.setStatus(Agent.AgentStatus.TERMINATED);
        agent.setAvailableForNewClients(false);
        agentRepository.save(agent);
        
        log.info("Agent soft deleted with ID: {}", id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AgentResponse> getAllAgents(Pageable pageable) {
        log.info("Fetching all agents with pagination");
        
        Page<Agent> agents = agentRepository.findAll(pageable);
        return agents.map(AgentResponse::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AgentResponse> searchAgents(String searchTerm, Pageable pageable) {
        log.info("Searching agents with term: {}", searchTerm);
        
        Page<Agent> agents = agentRepository.searchAgents(searchTerm, pageable);
        return agents.map(AgentResponse::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAgentsByAgency(String agency) {
        log.info("Fetching agents by agency: {}", agency);
        
        List<Agent> agents = agentRepository.findByAgencyContainingIgnoreCase(agency);
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAgentsBySpecialization(String specialization) {
        log.info("Fetching agents by specialization: {}", specialization);
        
        List<Agent> agents = agentRepository.findBySpecializationContainingIgnoreCase(specialization);
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAgentsByCity(String city) {
        log.info("Fetching agents by city: {}", city);
        
        List<Agent> agents = agentRepository.findByCityContainingIgnoreCase(city);
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAvailableAgents() {
        log.info("Fetching available agents");
        
        List<Agent> agents = agentRepository.findByAvailableForNewClientsTrue();
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AgentResponse> getTopRatedAgents(Pageable pageable) {
        log.info("Fetching top-rated agents");
        
        Page<Agent> agents = agentRepository.findTopRatedAgents(pageable);
        return agents.map(AgentResponse::fromEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAgentsByMinRating(BigDecimal minRating) {
        log.info("Fetching agents with minimum rating: {}", minRating);
        
        List<Agent> agents = agentRepository.findByRatingGreaterThanEqual(minRating);
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgentResponse> getAgentsByServiceArea(String area) {
        log.info("Fetching agents by service area: {}", area);
        
        List<Agent> agents = agentRepository.findByServiceAreasContaining(area);
        return agents.stream()
                .map(AgentResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public AgentResponse updateAgentStatus(Long id, Agent.AgentStatus status) {
        log.info("Updating agent status for ID: {} to {}", id, status);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        agent.setStatus(status);
        Agent updatedAgent = agentRepository.save(agent);
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    public AgentResponse updateAgentAvailability(Long id, Boolean available) {
        log.info("Updating agent availability for ID: {} to {}", id, available);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        agent.setAvailableForNewClients(available);
        Agent updatedAgent = agentRepository.save(agent);
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    public AgentResponse updateAgentRating(Long id, BigDecimal newRating, Integer totalReviews) {
        log.info("Updating agent rating for ID: {} to {} (total reviews: {})", id, newRating, totalReviews);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        agent.setRating(newRating);
        agent.setTotalReviews(totalReviews);
        Agent updatedAgent = agentRepository.save(agent);
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    public AgentResponse incrementPropertiesSold(Long id) {
        log.info("Incrementing properties sold count for agent ID: {}", id);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        agent.setPropertiesSold(agent.getPropertiesSold() + 1);
        Agent updatedAgent = agentRepository.save(agent);
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    public AgentResponse updateActiveListings(Long id, Integer count) {
        log.info("Updating active listings count for agent ID: {} to {}", id, count);
        
        Agent agent = agentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agent not found with ID: " + id));
        
        agent.setActiveListings(count);
        Agent updatedAgent = agentRepository.save(agent);
        
        return AgentResponse.fromEntity(updatedAgent);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isEmailTaken(String email) {
        return agentRepository.findByEmail(email).isPresent();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isLicenseNumberTaken(String licenseNumber) {
        return agentRepository.findByLicenseNumber(licenseNumber).isPresent();
    }
}