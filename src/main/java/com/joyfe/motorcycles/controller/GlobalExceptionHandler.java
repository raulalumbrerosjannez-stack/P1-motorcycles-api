package com.joyfe.motorcycles.controller;

import com.joyfe.motorcycles.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({DealershipNotFoundException.class, MotorcycleNotFoundException.class})
    public ProblemDetail handleNotFound(MotorcyclesException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle("Recurso no encontrado");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler({
        DuplicateVinException.class,
        DealershipCapacityExceededException.class,
        DealershipHasMotorcyclesException.class,
        MotorcycleAlreadySoldException.class
    })
    public ProblemDetail handleConflict(MotorcyclesException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setTitle("Conflicto de negocio");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler(InvalidMotorcycleDataException.class)
    public ProblemDetail handleBadRequest(InvalidMotorcycleDataException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problem.setTitle("Datos de entrada no válidos");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class})
    public ProblemDetail handleMalformedRequest(Exception ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Formato de petición o parámetro inválido: verifica los tipos de datos y valores permitidos"
        );
        problem.setTitle("Petición mal formada");
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}