package com.example.Customer_Service.client;

import com.example.Customer_Service.dto.PropertyDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "property-service")
public interface PropertyServiceClient {

    @GetMapping("/api/properties/{id}")
    PropertyDTO getPropertyById(@PathVariable("id") Long id, @RequestHeader("Authorization") String token);

    @GetMapping("/api/properties")
    List<PropertyDTO> getPropertiesByAgent(@RequestParam("agentId") Long agentId, @RequestHeader("Authorization") String token);

    @GetMapping("/api/properties/search")
    List<PropertyDTO> searchProperties(@RequestParam("type") String type, 
                                     @RequestParam("minPrice") Double minPrice,
                                     @RequestParam("maxPrice") Double maxPrice,
                                     @RequestHeader("Authorization") String token);
}