package com.example.Auth_Service.dto;

import com.example.Auth_Service.entity.User;

import java.util.Set;

public record AuthResponseDTO(
    String token,
    String tokenType,
    Long userId,
    String username,
    String email,
    String firstName,
    String lastName,
    Set<User.Role> roles,
    long expiresIn
) {
    public static AuthResponseDTO of(String token, User user, long expiresIn) {
        return new AuthResponseDTO(
            token,
            "Bearer",
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getFirstName(),
            user.getLastName(),
            user.getRoles(),
            expiresIn
        );
    }
}