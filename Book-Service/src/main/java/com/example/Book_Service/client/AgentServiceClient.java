package com.example.Book_Service.client;

import com.example.Book_Service.dto.AgentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "agent-service", fallback = AgentServiceClientFallback.class)
public interface AgentServiceClient {

    @GetMapping("/api/agents/{id}")
    AgentDTO getAgentById(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    @GetMapping("/api/agents/{id}/exists")
    Boolean agentExists(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);
}