package com.joyfe.motorcycles.repository;

import com.joyfe.motorcycles.model.Dealership;
import java.util.List;

public interface DealershipRepository extends Repository<Dealership, Long> {
    List<Dealership> findByCity(String city);
}