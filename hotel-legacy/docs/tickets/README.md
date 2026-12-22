# Backlog

Orden recomendado (como lo priorizaría un tech lead):

| # | Tipo | Título | Dificultad |
|---|------|--------|-----------|
| 001 | Bug | El CI está en rojo: precio mal calculado en estancias que cruzan de mes | Fácil |
| 002 | Bug | Pedir una habitación inexistente devuelve 500 | Fácil |
| 003 | Mejora | Validar los datos al crear un huésped | Fácil |
| 004 | Refactor | Reemplazar `System.out.println` por un logger | Fácil |
| 005 | Mejora | Validar las fechas de una reserva | Media |
| 006 | Bug | Se pueden reservar habitaciones ya ocupadas | Media |
| 007 | Feature | Cancelar una reserva | Media |
| 008 | Mejora | Manejo de errores global con `@RestControllerAdvice` | Media |
| 009 | Tests | Cubrir `RoomService` y los controladores con tests | Media |
| 010 | Refactor | No exponer entidades JPA en la API (usar DTOs) | Difícil |

Cada ticket es un issue: puedes crearlos todos en GitHub con `./crear-issues.sh`
(requiere GitHub CLI: `gh auth login`).
