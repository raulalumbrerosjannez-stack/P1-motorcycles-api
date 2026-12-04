package com.joyfe.motorcycles.service;

import com.joyfe.motorcycles.dto.DealershipRequest;
import com.joyfe.motorcycles.dto.DealershipResponse;
import com.joyfe.motorcycles.dto.MotorcycleSummaryResponse;
import com.joyfe.motorcycles.exception.DealershipHasMotorcyclesException;
import com.joyfe.motorcycles.exception.DealershipNotFoundException;
import com.joyfe.motorcycles.exception.InvalidMotorcycleDataException;
import com.joyfe.motorcycles.mapper.DealershipMapper;
import com.joyfe.motorcycles.mapper.MotorcycleMapper;
import com.joyfe.motorcycles.model.Dealership;
import com.joyfe.motorcycles.repository.DealershipRepository;
import com.joyfe.motorcycles.repository.MotorcycleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealershipService {

    private final DealershipRepository dealershipRepository;
    private final MotorcycleRepository motorcycleRepository;
    private final DealershipMapper dealershipMapper;
    private final MotorcycleMapper motorcycleMapper;

    public DealershipService(DealershipRepository dealershipRepository,
                             MotorcycleRepository motorcycleRepository,
                             DealershipMapper dealershipMapper,
                             MotorcycleMapper motorcycleMapper) {
        this.dealershipRepository = dealershipRepository;
        this.motorcycleRepository = motorcycleRepository;
        this.dealershipMapper = dealershipMapper;
        this.motorcycleMapper = motorcycleMapper;
    }

    public List<DealershipResponse> findAll(String city) {
        List<Dealership> dealerships = (city != null && !city.isBlank())
                ? dealershipRepository.findByCity(city.trim())
                : dealershipRepository.findAll();

        return dealerships.stream()
                .map(d -> dealershipMapper.toResponse(d, motorcycleRepository.countUnsoldByDealershipId(d.getId())))
                .toList();
    }

    public DealershipResponse findById(Long id) {
        Dealership dealership = dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));
        int currentStock = motorcycleRepository.countUnsoldByDealershipId(id);
        return dealershipMapper.toResponse(dealership, currentStock);
    }

    public List<MotorcycleSummaryResponse> findMotorcyclesByDealership(Long id) {
        if (!dealershipRepository.existsById(id)) {
            throw new DealershipNotFoundException(id);
        }
        return motorcycleRepository.findByDealershipId(id).stream()
                .map(motorcycleMapper::toSummary)
                .toList();
    }

    public DealershipResponse create(DealershipRequest request) {
        validateRequest(request);
        Long id = dealershipRepository.nextId();
        Dealership dealership = dealershipMapper.toEntity(id, request);
        dealershipRepository.save(dealership);
        return dealershipMapper.toResponse(dealership, 0);
    }

    public DealershipResponse update(Long id, DealershipRequest request) {
        Dealership existing = dealershipRepository.findById(id)
                .orElseThrow(() -> new DealershipNotFoundException(id));

        validateRequest(request);
        int currentStock = motorcycleRepository.countUnsoldByDealershipId(id);
        if (request.capacity() < currentStock) {
            throw new InvalidMotorcycleDataException(
                    "La nueva capacidad (" + request.capacity() + ") no puede ser menor que el stock actual en exposición (" + currentStock + ")"
            );
        }

        existing.setName(request.name());
        existing.setCity(request.city());
        existing.setEmail(request.email());
        existing.setCapacity(request.capacity());
        existing.setOpeningDate(request.openingDate());

        dealershipRepository.save(existing);
        return dealershipMapper.toResponse(existing, currentStock);
    }

    public void delete(Long id) {
        if (!dealershipRepository.existsById(id)) {
            throw new DealershipNotFoundException(id);
        }
        if (!motorcycleRepository.findByDealershipId(id).isEmpty()) {
            throw new DealershipHasMotorcyclesException(id);
        }
        dealershipRepository.deleteById(id);
    }

    private void validateRequest(DealershipRequest request) {
        if (request == null) {
            throw new InvalidMotorcycleDataException("El cuerpo de la petición no puede estar vacío");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new InvalidMotorcycleDataException("El nombre del concesionario es obligatorio");
        }
        if (request.city() == null || request.city().isBlank()) {
            throw new InvalidMotorcycleDataException("La ciudad del concesionario es obligatoria");
        }
        if (request.email() == null || !request.email().contains("@")) {
            throw new InvalidMotorcycleDataException("El correo electrónico del concesionario no es válido");
        }
        if (request.capacity() == null || request.capacity() <= 0) {
            throw new InvalidMotorcycleDataException("La capacidad del concesionario debe ser mayor que 0");
        }
        if (request.openingDate() == null) {
            throw new InvalidMotorcycleDataException("La fecha de apertura es obligatoria");
        }
    }
}