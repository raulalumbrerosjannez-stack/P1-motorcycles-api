package com.joyfe.motorcycles.model;

import java.time.LocalDate;

public class Dealership {
    private Long id;
    private String name;
    private String city;
    private String email;
    private Integer capacity;
    private LocalDate openingDate;

    public Dealership() {
    }

    public Dealership(Long id, String name, String city, String email, Integer capacity, LocalDate openingDate) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.email = email;
        this.capacity = capacity;
        this.openingDate = openingDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }
}