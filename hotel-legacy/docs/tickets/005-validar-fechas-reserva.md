# 005 - Validar las fechas de una reserva

**Tipo:** Mejora | **Dificultad:** Media

## Contexto
La API acepta reservas con salida anterior a la entrada, con fechas en el pasado o
con fechas nulas.

## Qué se espera
- [ ] `checkIn` y `checkOut` son obligatorios.
- [ ] `checkOut` debe ser posterior a `checkIn` (mínimo 1 noche).
- [ ] `checkIn` no puede estar en el pasado.
- [ ] Si algo falla, responde **400** con un mensaje que indique qué fecha está mal.
- [ ] Tests para cada regla (los casos "felices" ya existen en `BookingServiceTest`).

## Pistas
- Decide dónde viven las reglas: ¿anotaciones en el DTO, lógica en el servicio, o ambas? Justifica tu decisión en la descripción del PR.
- Cuidado con los tests que ya existen: ¿siguen siendo válidos con tus nuevas reglas?
