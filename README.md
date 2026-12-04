# Motorcycles API (`motorcycles-api`)

API REST desarrollada con **Java 22** y **Spring Boot** para la gestión de concesionarios y catálogo de motocicletas.

## Arquitectura del proyecto

El proyecto sigue una arquitectura por capas bajo `com.joyfe.motorcycles`:

- `model`: Entidades de dominio (`Dealership`, `Motorcycle`, `MotorcycleCategory`).
- `dto`: Records de entrada y salida (`Request`, `Response`, `SummaryResponse`, `MotorcycleStatusChange`).
- `mapper`: Conversión entre entidades y DTOs.
- `repository`: Interfaces genéricas y almacenamiento en memoria thread-safe (`ConcurrentHashMap` + `AtomicLong`).
- `service`: Lógica de negocio y validaciones.
- `controller`: Controladores REST (`/api/dealerships`, `/api/motorcycles`) y manejo global de excepciones (`@RestControllerAdvice`).

## Reglas de negocio implementadas

- **VIN único (`409 Conflict`):** No se permiten dos motocicletas con el mismo número de bastidor.
- **Control de aforo (`409 Conflict`):** Un concesionario no puede superar su capacidad máxima de motocicletas en exposición (no vendidas).
- **Integridad al eliminar (`409 Conflict`):** No se puede eliminar un concesionario que tenga motocicletas asociadas.
- **Control de venta (`409 Conflict`):** No se puede volver a marcar como vendida una motocicleta que ya lo estaba.
- **Validación de datos (`400 Bad Request`):** Comprobación de campos obligatorios, precios positivos, cilindrada mínima y capacidad válida.

## Endpoints principales

### Concesionarios (`/api/dealerships`)
- `GET /api/dealerships` — Lista todos los concesionarios (filtro opcional `?city=`).
- `GET /api/dealerships/{id}` — Obtiene el detalle de un concesionario y su stock actual.
- `GET /api/dealerships/{id}/motorcycles` — Lista las motocicletas de un concesionario.
- `POST /api/dealerships` — Crea un nuevo concesionario (`201 Created`).
- `PUT /api/dealerships/{id}` — Actualiza un concesionario existente.
- `DELETE /api/dealerships/{id}` — Elimina un concesionario (`204 No Content`).

### Motocicletas (`/api/motorcycles`)
- `GET /api/motorcycles` — Lista todas las motocicletas (filtros opcionales `?brand=`, `?category=`, `?sold=`).
- `GET /api/motorcycles/{id}` — Obtiene el detalle de una motocicleta.
- `POST /api/motorcycles` — Registra una nueva motocicleta (`201 Created`).
- `PUT /api/motorcycles/{id}` — Actualiza los datos completos de una motocicleta.
- `PATCH /api/motorcycles/{id}` — Marca una motocicleta como vendida o actualiza su precio.
- `DELETE /api/motorcycles/{id}` — Elimina una motocicleta (`204 No Content`).

## Ejecución y pruebas

1. Arrancar la aplicación:
   ```bash
   ./mvnw spring-boot:run