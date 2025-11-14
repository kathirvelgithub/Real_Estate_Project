package com.example.Auth_Service.service;

import com.example.Auth_Service.dto.AuthResponseDTO;
import com.example.Auth_Service.dto.LoginRequestDTO;
import com.example.Auth_Service.dto.RegisterRequestDTO;

public interface AuthService {
    AuthResponseDTO register(RegisterRequestDTO request);
    AuthResponseDTO login(LoginRequestDTO request);
    boolean validateToken(String token);
    AuthResponseDTO getUserInfo(String token);
    AuthResponseDTO refreshToken(String token);
}