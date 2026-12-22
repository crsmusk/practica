# 006 - Se pueden reservar habitaciones ya ocupadas

**Tipo:** Bug | **Dificultad:** Media | **Prioridad:** Alta

## Contexto
Recepción reporta que dos huéspedes llegaron el mismo día a la misma habitación. El
sistema permitió dos reservas con fechas que se cruzan.

## Qué se espera
- [ ] Si la habitación ya tiene una reserva `CONFIRMED` que se solapa con las fechas pedidas, la API responde **409 Conflict** con un mensaje claro.
- [ ] Una reserva que **sale** el día que otra **entra** NO es solapamiento (el check-out es por la mañana).
- [ ] Si no hay solapamiento, la reserva se crea normalmente.
- [ ] Tests: sin cruce, cruce total, cruce parcial por el inicio, cruce parcial por el final, y salida = entrada de la siguiente.

## Pistas
- Dos rangos `[a1, a2)` y `[b1, b2)` se solapan cuando `a1 < b2` y `b1 < a2`. Dibújalo en papel con 4 casos antes de programar.
- Puedes resolverlo con un método en `BookingRepository` (query derivada o `@Query`).
- ¿Qué pasa si dos peticiones llegan al mismo tiempo? Anota tu reflexión en el PR aunque no la resuelvas.
