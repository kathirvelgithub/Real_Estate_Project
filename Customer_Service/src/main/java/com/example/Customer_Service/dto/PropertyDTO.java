package com.example.Customer_Service.dto;

public class PropertyDTO {
    private Long id;
    private String title;
    private String description;
    private String address;
    private Double price;
    private String propertyType;
    private String status;
    private Long agentId;

    // Constructors
    public PropertyDTO() {}

    public PropertyDTO(Long id, String title, String description, String address, 
                      Double price, String propertyType, String status, Long agentId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.address = address;
        this.price = price;
        this.propertyType = propertyType;
        this.status = status;
        this.agentId = agentId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getPropertyType() { return propertyType; }
    public void setPropertyType(String propertyType) { this.propertyType = propertyType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getAgentId() { return agentId; }
    public void setAgentId(Long agentId) { this.agentId = agentId; }
}