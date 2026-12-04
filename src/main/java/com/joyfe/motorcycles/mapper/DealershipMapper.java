package com.joyfe.motorcycles.mapper;

import com.joyfe.motorcycles.dto.DealershipRequest;
import com.joyfe.motorcycles.dto.DealershipResponse;
import com.joyfe.motorcycles.dto.DealershipSummaryResponse;
import com.joyfe.motorcycles.model.Dealership;
import org.springframework.stereotype.Component;

@Component
public class DealershipMapper {

    public Dealership toEntity(Long id, DealershipRequest request) {
        return new Dealership(
            id,
            request.name(),
            request.city(),
            request.email(),
            request.capacity(),
            request.openingDate()
        );
    }

    public DealershipResponse toResponse(Dealership entity, int currentStock) {
        return new DealershipResponse(
            entity.getId(),
            entity.getName(),
            entity.getCity(),
            entity.getEmail(),
            entity.getCapacity(),
            entity.getOpeningDate(),
            currentStock
        );
    }

    public DealershipSummaryResponse toSummary(Dealership entity) {
        return new DealershipSummaryResponse(
            entity.getId(),
            entity.getName(),
            entity.getCity()
        );
    }
}