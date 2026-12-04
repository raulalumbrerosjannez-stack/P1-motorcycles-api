package com.joyfe.motorcycles.controller;

import com.joyfe.motorcycles.dto.MotorcycleRequest;
import com.joyfe.motorcycles.dto.MotorcycleResponse;
import com.joyfe.motorcycles.dto.MotorcycleStatusChange;
import com.joyfe.motorcycles.model.MotorcycleCategory;
import com.joyfe.motorcycles.service.MotorcycleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/motorcycles")
public class MotorcycleController {

    private final MotorcycleService motorcycleService;

    public MotorcycleController(MotorcycleService motorcycleService) {
        this.motorcycleService = motorcycleService;
    }

    @GetMapping
    public ResponseEntity<List<MotorcycleResponse>> getAll(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) MotorcycleCategory category,
            @RequestParam(required = false) Boolean sold) {
        return ResponseEntity.ok(motorcycleService.findAll(brand, category, sold));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MotorcycleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(motorcycleService.findById(id));
    }

    @PostMapping
    public ResponseEntity<MotorcycleResponse> create(@RequestBody MotorcycleRequest request) {
        MotorcycleResponse created = motorcycleService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MotorcycleResponse> update(@PathVariable Long id,
                                                     @RequestBody MotorcycleRequest request) {
        return ResponseEntity.ok(motorcycleService.update(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MotorcycleResponse> patchStatus(@PathVariable Long id,
                                                          @RequestBody MotorcycleStatusChange change) {
        return ResponseEntity.ok(motorcycleService.patchStatus(id, change));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        motorcycleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}