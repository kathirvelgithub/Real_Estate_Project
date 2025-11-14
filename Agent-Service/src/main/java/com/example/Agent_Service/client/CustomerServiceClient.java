package com.example.Agent_Service.client;

import com.example.Agent_Service.dto.CustomerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "customer-service")
public interface CustomerServiceClient {

    @GetMapping("/api/customers/{id}")
    CustomerDTO getCustomerById(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    @GetMapping("/api/customers/{id}/exists")
    Boolean customerExists(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);
}