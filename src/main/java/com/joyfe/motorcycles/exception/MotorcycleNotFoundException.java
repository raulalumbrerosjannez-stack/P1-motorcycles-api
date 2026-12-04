package com.joyfe.motorcycles.exception;

public class MotorcycleNotFoundException extends MotorcyclesException {
    public MotorcycleNotFoundException(Long id) {
        super("No se encontró la motocicleta con id: " + id);
    }
}