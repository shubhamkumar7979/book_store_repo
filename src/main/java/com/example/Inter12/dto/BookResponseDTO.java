package com.example.Inter12.dto;

import lombok.Data;

import java.util.List;

@Data
public class BookResponseDTO {
    private Long id;
    private String name;
    private List<LocationDTO> locations;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<LocationDTO> getLocations() {
        return locations;
    }

    public void setLocations(List<LocationDTO> locations) {
        this.locations = locations;
    }
}