package com.example.Agent_Service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for token response
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentTokenResponse {

    private String accessToken;
    
    private String refreshToken;
    
    private String tokenType = "Bearer";
    
    private Long expiresIn;
    
    private String email;
    
    private String role;
}