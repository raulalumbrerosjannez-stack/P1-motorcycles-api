package com.joyfe.motorcycles.exception;

public class MotorcycleAlreadySoldException extends MotorcyclesException {
    public MotorcycleAlreadySoldException(Long id) {
        super("La motocicleta " + id + " ya está marcada como vendida");
    }
}