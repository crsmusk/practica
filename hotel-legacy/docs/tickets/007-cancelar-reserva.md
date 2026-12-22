# 007 - Cancelar una reserva

**Tipo:** Feature | **Dificultad:** Media

## Contexto
Hoy no hay forma de cancelar una reserva. Recepción las borra a mano en la base de datos.

## Qué se espera
- [ ] Nuevo endpoint `PATCH /api/bookings/{id}/cancel` que cambia el estado a `CANCELLED`.
- [ ] No se borra el registro: queda para histórico.
- [ ] Cancelar una reserva ya cancelada responde **409** (o **400**; decide y justifica en el PR).
- [ ] Reserva inexistente responde 404.
- [ ] Una reserva `CANCELLED` **no** debe bloquear la habitación (revisa el ticket 006).
- [ ] Tests del servicio.

## Pistas
- Dibuja los estados posibles de una reserva y las transiciones permitidas.
- ¿Por qué `PATCH` y no `DELETE`?
