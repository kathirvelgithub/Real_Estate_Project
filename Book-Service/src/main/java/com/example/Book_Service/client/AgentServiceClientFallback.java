package com.example.Book_Service.client;

import com.example.Book_Service.dto.AgentDTO;
import org.springframework.stereotype.Component;

@Component
public class AgentServiceClientFallback implements AgentServiceClient {

    @Override
    public AgentDTO getAgentById(Long id, String token) {
        AgentDTO fallbackAgent = new AgentDTO();
        fallbackAgent.setId(id);
        fallbackAgent.setName("Agent Service Unavailable");
        fallbackAgent.setEmail("unavailable@service.com");
        return fallbackAgent;
    }

    @Override
    public Boolean agentExists(Long id, String token) {
        return false; // Default to false when service is unavailable
    }
}