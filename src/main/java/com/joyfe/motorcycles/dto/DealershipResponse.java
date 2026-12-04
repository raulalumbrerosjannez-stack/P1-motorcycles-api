package com.joyfe.motorcycles.dto;

import java.time.LocalDate;

public record DealershipResponse(
    Long id,
    String name,
    String city,
    String email,
    Integer capacity,
    LocalDate openingDate,
    int currentStock
) {}