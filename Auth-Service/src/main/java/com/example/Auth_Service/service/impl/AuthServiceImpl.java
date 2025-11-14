package com.example.Auth_Service.service.impl;

import com.example.Auth_Service.dto.AuthResponseDTO;
import com.example.Auth_Service.dto.LoginRequestDTO;
import com.example.Auth_Service.dto.RegisterRequestDTO;
import com.example.Auth_Service.entity.User;
import com.example.Auth_Service.exception.AuthException;
import com.example.Auth_Service.repository.UserRepository;
import com.example.Auth_Service.service.AuthService;
import com.example.Auth_Service.util.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthServiceImpl(UserRepository userRepository, 
                          PasswordEncoder passwordEncoder, 
                          JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {
        log.info("Registering new user: {}", request.username());

        // Check if username already exists
        if (userRepository.existsByUsername(request.username())) {
            throw new AuthException("Username already exists: " + request.username());
        }

        // Check if email already exists
        if (userRepository.existsByEmail(request.email())) {
            throw new AuthException("Email already exists: " + request.email());
        }

        // Create new user
        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhoneNumber(request.phoneNumber());
        user.setStatus(User.UserStatus.ACTIVE);
        
        // Set default role as CUSTOMER if no roles provided
        if (request.roles() == null || request.roles().isEmpty()) {
            user.setRoles(Set.of(User.Role.CUSTOMER));
        } else {
            user.setRoles(request.roles());
        }

        User savedUser = userRepository.save(user);
        log.info("User registered successfully: {}", savedUser.getUsername());

        // Generate JWT token
        String token = jwtUtil.generateToken(savedUser.getUsername(), savedUser.getRoles());
        
        return AuthResponseDTO.of(token, savedUser, jwtUtil.getExpiration());
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        log.info("User login attempt: {}", request.username());

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new AuthException("Invalid username or password"));

        if (user.getStatus() != User.UserStatus.ACTIVE) {
            throw new AuthException("Account is not active");
        }

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new AuthException("Invalid username or password");
        }

        log.info("User login successful: {}", user.getUsername());

        // Generate JWT token
        String token = jwtUtil.generateToken(user.getUsername(), user.getRoles());
        
        return AuthResponseDTO.of(token, user, jwtUtil.getExpiration());
    }

    @Override
    public boolean validateToken(String token) {
        try {
            return jwtUtil.validateToken(token);
        } catch (Exception e) {
            log.error("Token validation failed: {}", e.getMessage());
            return false;
        }
    }

    @Override
    public AuthResponseDTO getUserInfo(String token) {
        if (!jwtUtil.validateToken(token)) {
            throw new AuthException("Invalid token");
        }

        String username = jwtUtil.extractUsername(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AuthException("User not found"));

        return AuthResponseDTO.of(token, user, jwtUtil.getRemainingExpiration(token));
    }

    @Override
    public AuthResponseDTO refreshToken(String token) {
        if (!jwtUtil.validateToken(token)) {
            throw new AuthException("Invalid token");
        }

        String username = jwtUtil.extractUsername(token);
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new AuthException("User not found"));

        if (user.getStatus() != User.UserStatus.ACTIVE) {
            throw new AuthException("Account is not active");
        }

        // Generate new token
        String newToken = jwtUtil.generateToken(user.getUsername(), user.getRoles());
        
        log.info("Token refreshed for user: {}", user.getUsername());
        return AuthResponseDTO.of(newToken, user, jwtUtil.getExpiration());
    }
}