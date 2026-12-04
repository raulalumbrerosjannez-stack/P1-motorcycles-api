package com.joyfe.motorcycles.dto;

import com.joyfe.motorcycles.model.MotorcycleCategory;
import java.math.BigDecimal;

public record MotorcycleRequest(
    String vin,
    String brand,
    String model,
    Integer year,
    Integer displacementCc,
    BigDecimal price,
    MotorcycleCategory category,
    Long dealershipId
) {}