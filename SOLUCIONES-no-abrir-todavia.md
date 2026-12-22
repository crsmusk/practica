# Soluciones y notas (no abrir antes de intentarlo)

Primero intenta cada ticket por tu cuenta. Si te atascas más de 30 minutos, pídele pistas
a Claude pegando tu código y el error. Esta hoja es el último recurso.

## 001 - Precio
`Period.between(a, b).getDays()` devuelve solo la parte de **días** del periodo
(años y meses van aparte). Del 10/01 al 12/02 es `1 mes y 2 días` → `getDays() = 2`.
Solución: `ChronoUnit.DAYS.between(checkIn, checkOut)`.

## 002 - 404
`orElseThrow()` sin argumentos lanza `NoSuchElementException`, que Spring convierte en 500.
Solución: lanzar una excepción propia con `@ResponseStatus(HttpStatus.NOT_FOUND)` (o
manejarla con un `@ExceptionHandler`) y usar `orElseThrow(() -> new ResourceNotFoundException(...))`.

## 003 - Validación
`@NotBlank` en `name`, `@NotBlank @Email` en `email`, y `@Valid @RequestBody` en el controlador.

## 004 - Logger
`private static final Logger log = LoggerFactory.getLogger(BookingService.class);`

## 005 - Fechas
`@NotNull` + `@FutureOrPresent` en el DTO, y la regla `checkOut.isAfter(checkIn)` en el servicio
(compara dos campos, por eso no encaja bien en una anotación simple). Lanza una excepción que termine en 400.

## 006 - Solapamiento
En `BookingRepository`:
```java
boolean existsByRoomIdAndStatusAndCheckInLessThanAndCheckOutGreaterThan(
        Long roomId, String status, LocalDate checkOut, LocalDate checkIn);
```
Se llama con `(roomId, "CONFIRMED", request.checkOut(), request.checkIn())`.
Para la concurrencia real hace falta un bloqueo o una restricción en la base de datos.

## 007 - Cancelar
Valida el estado actual antes de cambiarlo. El filtro por `CONFIRMED` del ticket 006 ya hace que
una cancelada no bloquee la habitación.

## 008 - Errores globales
Una clase `@RestControllerAdvice` con un `@ExceptionHandler` por tipo de excepción y un `record ErrorResponse(...)`.

## 009 - Tests
`@WebMvcTest(RoomController.class)` + `@MockBean RoomService` + `MockMvc`.

## 010 - DTOs
Crea `RoomResponse`, `GuestResponse`, `BookingResponse` como `record`, y un mapper con métodos estáticos.
