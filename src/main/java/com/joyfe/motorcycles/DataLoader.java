package com.joyfe.motorcycles;

import com.joyfe.motorcycles.dto.DealershipRequest;
import com.joyfe.motorcycles.dto.DealershipResponse;
import com.joyfe.motorcycles.dto.MotorcycleRequest;
import com.joyfe.motorcycles.model.MotorcycleCategory;
import com.joyfe.motorcycles.service.DealershipService;
import com.joyfe.motorcycles.service.MotorcycleService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    private final DealershipService dealershipService;
    private final MotorcycleService motorcycleService;

    public DataLoader(DealershipService dealershipService, MotorcycleService motorcycleService) {
        this.dealershipService = dealershipService;
        this.motorcycleService = motorcycleService;
    }

    @Override
    public void run(String... args) {
        DealershipResponse d1 = dealershipService.create(new DealershipRequest(
                "MotoMadrid Centro",
                "Madrid",
                "contacto@motomadrid.es",
                3,
                LocalDate.of(2015, 4, 10)
        ));

        DealershipResponse d2 = dealershipService.create(new DealershipRequest(
                "Costa Brava Riders",
                "Barcelona",
                "ventas@costabravariders.es",
                5,
                LocalDate.of(2019, 9, 22)
        ));

        // Concesionario 1 con capacidad 3 (cargamos 2 motos para dejar 1 hueco y poder probar el 409 al llenarlo)
        motorcycleService.create(new MotorcycleRequest(
                "JYARN43E000012345",
                "Yamaha",
                "MT-07",
                2024,
                689,
                new BigDecimal("7999.00"),
                MotorcycleCategory.NAKED,
                d1.id()
        ));

        motorcycleService.create(new MotorcycleRequest(
                "ZDMAA02A00B054321",
                "Ducati",
                "Panigale V2",
                2025,
                955,
                new BigDecimal("19890.00"),
                MotorcycleCategory.SPORT,
                d1.id()
        ));

        // Concesionario 2
        motorcycleService.create(new MotorcycleRequest(
                "WB10J9100K6098765",
                "BMW",
                "R 1300 GS",
                2025,
                1300,
                new BigDecimal("21450.00"),
                MotorcycleCategory.TRAIL,
                d2.id()
        ));

        motorcycleService.create(new MotorcycleRequest(
                "JH2PC4000MK112233",
                "Honda",
                "Forza 350",
                2024,
                330,
                new BigDecimal("6350.00"),
                MotorcycleCategory.SCOOTER,
                d2.id()
        ));
    }
}