# 010 - No exponer entidades JPA en la API (usar DTOs)

**Tipo:** Refactor | **Dificultad:** Difícil

## Contexto
Los controladores reciben y devuelven las entidades directamente. Hoy `GET /api/bookings`
devuelve la habitación y el huésped completos dentro de cada reserva, y `POST /api/rooms`
permite al cliente enviar un `id` que no debería controlar.

## Qué se espera
- [ ] DTOs de entrada y de salida para `Room`, `Guest` y `Booking`.
- [ ] Las entidades JPA ya no aparecen en la firma de ningún controlador.
- [ ] La respuesta de una reserva incluye solo lo necesario (por ejemplo `roomNumber`, `guestName`, fechas, precio, estado).
- [ ] Mapeo hecho a mano o con un método estático/mapper simple (sin añadir librerías sin justificarlo en el PR).
- [ ] Todos los tests siguen pasando y se ajustan los necesarios.

## Pistas
- Es un cambio grande: hazlo en **varios commits pequeños** (o varios PRs, uno por recurso).
- Investiga qué es el problema de "mass assignment" y por qué los DTOs ayudan.
