package com.joyfe.motorcycles.dto;

import com.joyfe.motorcycles.model.MotorcycleCategory;
import java.math.BigDecimal;

public record MotorcycleSummaryResponse(
    Long id,
    String vin,
    String brand,
    String model,
    BigDecimal price,
    boolean sold,
    MotorcycleCategory category
) {}
