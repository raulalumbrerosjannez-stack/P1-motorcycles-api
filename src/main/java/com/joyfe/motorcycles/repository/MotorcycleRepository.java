package com.joyfe.motorcycles.repository;

import com.joyfe.motorcycles.model.Motorcycle;
import java.util.List;
import java.util.Optional;

public interface MotorcycleRepository extends Repository<Motorcycle, Long> {
    Optional<Motorcycle> findByVin(String vin);
    List<Motorcycle> findByDealershipId(Long dealershipId);
    int countUnsoldByDealershipId(Long dealershipId);
}