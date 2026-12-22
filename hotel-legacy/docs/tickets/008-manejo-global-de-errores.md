# 008 - Manejo de errores global con `@RestControllerAdvice`

**Tipo:** Mejora | **Dificultad:** Media

## Contexto
Cada error devuelve un formato distinto (a veces HTML, a veces JSON raro). El equipo de
frontend necesita un formato único.

## Qué se espera
- [ ] Todos los errores devuelven el mismo JSON, por ejemplo:
  ```json
  { "status": 404, "error": "Not Found", "message": "Habitación 999 no encontrada", "timestamp": "2030-01-10T10:00:00" }
  ```
- [ ] Un `@RestControllerAdvice` centraliza: recurso no encontrado (404), validación (400), conflicto (409) y error inesperado (500).
- [ ] El 500 **no** filtra el stack trace ni detalles internos al cliente (pero sí se loguea).
- [ ] Se eliminan los manejos de error duplicados que se hayan hecho en tickets anteriores.
- [ ] Tests con `MockMvc` verificando el formato.

## Pistas
- Investiga `@ExceptionHandler`, `ResponseEntity` y `MethodArgumentNotValidException`.
