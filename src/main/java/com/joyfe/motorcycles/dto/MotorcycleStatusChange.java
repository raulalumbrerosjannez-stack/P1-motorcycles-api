package com.joyfe.motorcycles.dto;

import java.math.BigDecimal;

public record MotorcycleStatusChange(
    Boolean sold,
    BigDecimal price
) {}