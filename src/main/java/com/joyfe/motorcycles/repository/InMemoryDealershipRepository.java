package com.joyfe.motorcycles.repository;

import com.joyfe.motorcycles.model.Dealership;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryDealershipRepository implements DealershipRepository {

    private final Map<Long, Dealership> storage = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @Override
    public Long nextId() {
        return sequence.incrementAndGet();
    }

    @Override
    public List<Dealership> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Dealership> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Dealership save(Dealership entity) {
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
    public List<Dealership> findByCity(String city) {
        return storage.values().stream()
            .filter(d -> d.getCity() != null && d.getCity().equalsIgnoreCase(city))
            .toList();
    }
}