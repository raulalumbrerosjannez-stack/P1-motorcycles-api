package com.joyfe.motorcycles.exception;

public class DuplicateVinException extends MotorcyclesException {
    public DuplicateVinException(String vin) {
        super("Ya existe una motocicleta registrada con el bastidor (VIN): " + vin);
    }
}