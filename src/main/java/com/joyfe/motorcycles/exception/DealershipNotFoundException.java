package com.joyfe.motorcycles.exception;

public class DealershipNotFoundException extends MotorcyclesException {
    public DealershipNotFoundException(Long id) {
        super("No se encontró el concesionario con id: " + id);
    }
}