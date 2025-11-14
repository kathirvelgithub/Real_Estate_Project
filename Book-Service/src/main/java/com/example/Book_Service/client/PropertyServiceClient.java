package com.example.Book_Service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "property-service", fallback = PropertyServiceClientFallback.class)
public interface PropertyServiceClient {

    @GetMapping("/api/properties/{id}")
    PropertyDTO getPropertyById(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    @GetMapping("/api/properties/{id}/exists")
    Boolean propertyExists(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    record PropertyDTO(
            Long id,
            String title,
            String description,
            Double price,
            String location,
            String status,
            Long agentId
    ) {}
}