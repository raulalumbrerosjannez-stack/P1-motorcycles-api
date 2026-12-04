package com.joyfe.motorcycles.exception;

public abstract class MotorcyclesException extends RuntimeException {
    protected MotorcyclesException(String message) {
        super(message);
    }
}