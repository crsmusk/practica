# 002 - Pedir una habitación inexistente devuelve 500

**Tipo:** Bug | **Dificultad:** Fácil | **Prioridad:** Alta

## Contexto
`GET /api/rooms/999` responde **500 Internal Server Error**. Un 500 significa "el servidor
falló", pero aquí el cliente pidió algo que no existe.

## Qué se espera
- [ ] `GET /api/rooms/{id}` con un id inexistente responde **404 Not Found** con un mensaje claro (por ejemplo "Habitación 999 no encontrada").
- [ ] Mismo comportamiento para `GET /api/bookings/{id}`.
- [ ] Al crear una reserva con `roomId` o `guestId` inexistente, responde 404 y no 500.
- [ ] Test que cubra al menos el caso de la habitación.

## Pistas
- Reproduce primero con `curl -i http://localhost:8080/api/rooms/999` y lee el stack trace en la consola.
- Piensa en crear una excepción propia (por ejemplo `ResourceNotFoundException`). Más adelante el ticket 008 centralizará el manejo de errores, así que por ahora basta con que funcione bien y sea simple.
