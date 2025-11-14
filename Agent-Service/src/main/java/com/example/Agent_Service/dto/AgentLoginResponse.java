package com.example.Agent_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for agent login response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentLoginResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";
    private Long expiresIn;
    private AgentResponse agent;
    
    public AgentLoginResponse(String accessToken, String refreshToken, Long expiresIn, AgentResponse agent) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresIn = expiresIn;
        this.agent = agent;
    }
}