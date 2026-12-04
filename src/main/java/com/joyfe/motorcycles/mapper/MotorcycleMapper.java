package com.joyfe.motorcycles.mapper;

import com.joyfe.motorcycles.dto.DealershipSummaryResponse;
import com.joyfe.motorcycles.dto.MotorcycleRequest;
import com.joyfe.motorcycles.dto.MotorcycleResponse;
import com.joyfe.motorcycles.dto.MotorcycleSummaryResponse;
import com.joyfe.motorcycles.model.Dealership;
import com.joyfe.motorcycles.model.Motorcycle;
import org.springframework.stereotype.Component;

@Component
public class MotorcycleMapper {

    private final DealershipMapper dealershipMapper;

    public MotorcycleMapper(DealershipMapper dealershipMapper) {
        this.dealershipMapper = dealershipMapper;
    }

    public Motorcycle toEntity(Long id, MotorcycleRequest request) {
        return new Motorcycle(
            id,
            request.vin(),
            request.brand(),
            request.model(),
            request.year(),
            request.displacementCc(),
            request.price(),
            false,
            request.category(),
            request.dealershipId()
        );
    }

    public MotorcycleResponse toResponse(Motorcycle entity, Dealership dealership) {
        DealershipSummaryResponse dealershipSummary = dealership != null
            ? dealershipMapper.toSummary(dealership)
            : null;

        return new MotorcycleResponse(
            entity.getId(),
            entity.getVin(),
            entity.getBrand(),
            entity.getModel(),
            entity.getYear(),
            entity.getDisplacementCc(),
            entity.getPrice(),
            entity.isSold(),
            entity.getCategory(),
            dealershipSummary
        );
    }

    public MotorcycleSummaryResponse toSummary(Motorcycle entity) {
        return new MotorcycleSummaryResponse(
            entity.getId(),
            entity.getVin(),
            entity.getBrand(),
            entity.getModel(),
            entity.getPrice(),
            entity.isSold(),
            entity.getCategory()
        );
    }
}