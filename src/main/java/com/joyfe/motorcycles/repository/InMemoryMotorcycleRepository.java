package com.joyfe.motorcycles.repository;

import com.joyfe.motorcycles.model.Motorcycle;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryMotorcycleRepository implements MotorcycleRepository {

    private final Map<Long, Motorcycle> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Motorcycle> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Motorcycle> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Motorcycle save(Motorcycle entity) {
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    @Override
    public Optional<Motorcycle> findByVin(String vin) {
        return storage.values().stream()
            .filter(m -> m.getVin() != null && m.getVin().equalsIgnoreCase(vin))
            .findFirst();
    }

    @Override
    public List<Motorcycle> findByDealershipId(Long dealershipId) {
        return storage.values().stream()
            .filter(m -> dealershipId.equals(m.getDealershipId()))
            .toList();
    }

    @Override
    public int countUnsoldByDealershipId(Long dealershipId) {
        return (int) storage.values().stream()
            .filter(m -> dealershipId.equals(m.getDealershipId()) && !m.isSold())
            .count();
    }
}