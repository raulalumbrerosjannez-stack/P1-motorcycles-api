package com.joyfe.motorcycles.service;

import com.joyfe.motorcycles.dto.MotorcycleRequest;
import com.joyfe.motorcycles.dto.MotorcycleResponse;
import com.joyfe.motorcycles.dto.MotorcycleStatusChange;
import com.joyfe.motorcycles.exception.*;
import com.joyfe.motorcycles.mapper.MotorcycleMapper;
import com.joyfe.motorcycles.model.Dealership;
import com.joyfe.motorcycles.model.Motorcycle;
import com.joyfe.motorcycles.model.MotorcycleCategory;
import com.joyfe.motorcycles.repository.DealershipRepository;
import com.joyfe.motorcycles.repository.MotorcycleRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@Service
public class MotorcycleService {

    private final MotorcycleRepository motorcycleRepository;
    private final DealershipRepository dealershipRepository;
    private final MotorcycleMapper motorcycleMapper;

    public MotorcycleService(MotorcycleRepository motorcycleRepository,
                             DealershipRepository dealershipRepository,
                             MotorcycleMapper motorcycleMapper) {
        this.motorcycleRepository = motorcycleRepository;
        this.dealershipRepository = dealershipRepository;
        this.motorcycleMapper = motorcycleMapper;
    }

    public List<MotorcycleResponse> findAll(String brand, MotorcycleCategory category, Boolean sold) {
        return motorcycleRepository.findAll().stream()
                .filter(m -> brand == null || brand.isBlank() || m.getBrand().equalsIgnoreCase(brand.trim()))
                .filter(m -> category == null || m.getCategory() == category)
                .filter(m -> sold == null || m.isSold() == sold)
                .map(this::toResponseWithDealership)
                .toList();
    }

    public MotorcycleResponse findById(Long id) {
        Motorcycle motorcycle = motorcycleRepository.findById(id)
                .orElseThrow(() -> new MotorcycleNotFoundException(id));
        return toResponseWithDealership(motorcycle);
    }

    public MotorcycleResponse create(MotorcycleRequest request) {
        validateRequest(request);

        if (motorcycleRepository.findByVin(request.vin().trim()).isPresent()) {
            throw new DuplicateVinException(request.vin().trim());
        }

        Dealership dealership = dealershipRepository.findById(request.dealershipId())
                .orElseThrow(() -> new DealershipNotFoundException(request.dealershipId()));

        int currentStock = motorcycleRepository.countUnsoldByDealershipId(dealership.getId());
        if (currentStock >= dealership.getCapacity()) {
            throw new DealershipCapacityExceededException(dealership.getId(), dealership.getCapacity());
        }

        Long id = motorcycleRepository.nextId();
        Motorcycle motorcycle = motorcycleMapper.toEntity(id, request);
        motorcycle.setVin(request.vin().trim().toUpperCase());
        motorcycleRepository.save(motorcycle);

        return motorcycleMapper.toResponse(motorcycle, dealership);
    }

    public MotorcycleResponse update(Long id, MotorcycleRequest request) {
        Motorcycle existing = motorcycleRepository.findById(id)
                .orElseThrow(() -> new MotorcycleNotFoundException(id));

        validateRequest(request);

        String normalizedVin = request.vin().trim().toUpperCase();
        motorcycleRepository.findByVin(normalizedVin)
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new DuplicateVinException(normalizedVin);
                });

        Dealership targetDealership = dealershipRepository.findById(request.dealershipId())
                .orElseThrow(() -> new DealershipNotFoundException(request.dealershipId()));

        boolean movingToAnotherDealership = !existing.getDealershipId().equals(targetDealership.getId());
        if (movingToAnotherDealership && !existing.isSold()) {
            int targetStock = motorcycleRepository.countUnsoldByDealershipId(targetDealership.getId());
            if (targetStock >= targetDealership.getCapacity()) {
                throw new DealershipCapacityExceededException(targetDealership.getId(), targetDealership.getCapacity());
            }
        }

        existing.setVin(normalizedVin);
        existing.setBrand(request.brand().trim());
        existing.setModel(request.model().trim());
        existing.setYear(request.year());
        existing.setDisplacementCc(request.displacementCc());
        existing.setPrice(request.price());
        existing.setCategory(request.category());
        existing.setDealershipId(targetDealership.getId());

        motorcycleRepository.save(existing);
        return motorcycleMapper.toResponse(existing, targetDealership);
    }

    public MotorcycleResponse patchStatus(Long id, MotorcycleStatusChange change) {
        if (change == null || (change.sold() == null && change.price() == null)) {
            throw new InvalidMotorcycleDataException("Debe indicar al menos 'sold' o 'price' para actualizar la motocicleta");
        }

        Motorcycle existing = motorcycleRepository.findById(id)
                .orElseThrow(() -> new MotorcycleNotFoundException(id));

        if (change.sold() != null) {
            if (change.sold()) {
                if (existing.isSold()) {
                    throw new MotorcycleAlreadySoldException(id);
                }
                existing.setSold(true);
            } else {
                // Si vuelve a exposición, comprobar que el concesionario tiene sitio
                Dealership dealership = dealershipRepository.findById(existing.getDealershipId())
                        .orElseThrow(() -> new DealershipNotFoundException(existing.getDealershipId()));
                if (existing.isSold()) {
                    int currentStock = motorcycleRepository.countUnsoldByDealershipId(dealership.getId());
                    if (currentStock >= dealership.getCapacity()) {
                        throw new DealershipCapacityExceededException(dealership.getId(), dealership.getCapacity());
                    }
                }
                existing.setSold(false);
            }
        }

        if (change.price() != null) {
            if (change.price().compareTo(BigDecimal.ZERO) <= 0) {
                throw new InvalidMotorcycleDataException("El precio debe ser mayor que 0");
            }
            existing.setPrice(change.price());
        }

        motorcycleRepository.save(existing);
        return toResponseWithDealership(existing);
    }

    public void delete(Long id) {
        if (!motorcycleRepository.existsById(id)) {
            throw new MotorcycleNotFoundException(id);
        }
        motorcycleRepository.deleteById(id);
    }

    private MotorcycleResponse toResponseWithDealership(Motorcycle motorcycle) {
        Dealership dealership = dealershipRepository.findById(motorcycle.getDealershipId()).orElse(null);
        return motorcycleMapper.toResponse(motorcycle, dealership);
    }

    private void validateRequest(MotorcycleRequest request) {
        if (request == null) {
            throw new InvalidMotorcycleDataException("El cuerpo de la petición no puede estar vacío");
        }
        if (request.vin() == null || request.vin().isBlank()) {
            throw new InvalidMotorcycleDataException("El número de bastidor (VIN) es obligatorio");
        }
        if (request.brand() == null || request.brand().isBlank()) {
            throw new InvalidMotorcycleDataException("La marca de la motocicleta es obligatoria");
        }
        if (request.model() == null || request.model().isBlank()) {
            throw new InvalidMotorcycleDataException("El modelo de la motocicleta es obligatorio");
        }
        int maxYear = Year.now().getValue() + 1;
        if (request.year() == null || request.year() < 1900 || request.year() > maxYear) {
            throw new InvalidMotorcycleDataException("El año debe estar entre 1900 y " + maxYear);
        }
        if (request.displacementCc() == null || request.displacementCc() < 49) {
            throw new InvalidMotorcycleDataException("La cilindrada debe ser de al menos 49 cc");
        }
        if (request.price() == null || request.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidMotorcycleDataException("El precio debe ser mayor que 0");
        }
        if (request.category() == null) {
            throw new InvalidMotorcycleDataException("La categoría de la motocicleta es obligatoria");
        }
        if (request.dealershipId() == null) {
            throw new InvalidMotorcycleDataException("El id del concesionario es obligatorio");
        }
    }
}