package com.joyfe.motorcycles.exception;

public class DealershipCapacityExceededException extends MotorcyclesException {
    public DealershipCapacityExceededException(Long dealershipId, int capacity) {
        super("El concesionario " + dealershipId + " ha alcanzado su capacidad máxima de exposición (" + capacity + " motos)");
    }
}