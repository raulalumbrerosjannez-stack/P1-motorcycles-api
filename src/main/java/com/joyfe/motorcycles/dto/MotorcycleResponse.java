package com.joyfe.motorcycles.dto;

import com.joyfe.motorcycles.model.MotorcycleCategory;
import java.math.BigDecimal;

public record MotorcycleResponse(
    Long id,
    String vin,
    String brand,
    String model,
    Integer year,
    Integer displacementCc,
    BigDecimal price,
    boolean sold,
    MotorcycleCategory category,
    DealershipSummaryResponse dealership
) {}