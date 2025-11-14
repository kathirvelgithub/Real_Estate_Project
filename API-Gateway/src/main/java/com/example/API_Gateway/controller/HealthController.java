package com.example.API_Gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Mono<String> health() {
        return Mono.just("API Gateway is running!");
    }

    @GetMapping("/")
    public Mono<String> home() {
        return Mono.just("Welcome to Real Estate API Gateway!");
    }
}