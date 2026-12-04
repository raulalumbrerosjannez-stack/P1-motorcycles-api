package com.joyfe.motorcycles.dto;

import java.time.LocalDate;

public record DealershipRequest(
    String name,
    String city,
    String email,
    Integer capacity,
    LocalDate openingDate
) {}