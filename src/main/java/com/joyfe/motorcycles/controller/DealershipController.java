package com.joyfe.motorcycles.controller;

import com.joyfe.motorcycles.dto.DealershipRequest;
import com.joyfe.motorcycles.dto.DealershipResponse;
import com.joyfe.motorcycles.dto.MotorcycleSummaryResponse;
import com.joyfe.motorcycles.service.DealershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/dealerships")
public class DealershipController {

    private final DealershipService dealershipService;

    public DealershipController(DealershipService dealershipService) {
        this.dealershipService = dealershipService;
    }

    @GetMapping
    public ResponseEntity<List<DealershipResponse>> getAll(@RequestParam(required = false) String city) {
        return ResponseEntity.ok(dealershipService.findAll(city));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DealershipResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(dealershipService.findById(id));
    }

    @GetMapping("/{id}/motorcycles")
    public ResponseEntity<List<MotorcycleSummaryResponse>> getMotorcycles(@PathVariable Long id) {
        return ResponseEntity.ok(dealershipService.findMotorcyclesByDealership(id));
    }

    @PostMapping
    public ResponseEntity<DealershipResponse> create(@RequestBody DealershipRequest request) {
        DealershipResponse created = dealershipService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DealershipResponse> update(@PathVariable Long id,
                                                     @RequestBody DealershipRequest request) {
        return ResponseEntity.ok(dealershipService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        dealershipService.delete(id);
        return ResponseEntity.noContent().build();
    }
}