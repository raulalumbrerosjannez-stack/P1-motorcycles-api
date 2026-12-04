package com.joyfe.motorcycles.exception;

public class DealershipHasMotorcyclesException extends MotorcyclesException {
    public DealershipHasMotorcyclesException(Long dealershipId) {
        super("No se puede eliminar el concesionario " + dealershipId + " porque tiene motocicletas asociadas");
    }
}