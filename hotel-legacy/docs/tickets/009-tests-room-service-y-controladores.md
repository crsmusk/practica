# 009 - Cubrir `RoomService` y los controladores con tests

**Tipo:** Tests | **Dificultad:** Media

## Contexto
`RoomService`, `GuestService` y los controladores no tienen tests. Antes de seguir
añadiendo funcionalidades queremos una red de seguridad.

## Qué se espera
- [ ] Tests unitarios de `RoomService` con Mockito (caso feliz y habitación no encontrada).
- [ ] Tests de `RoomController` y `BookingController` con `@WebMvcTest` y `MockMvc` (códigos de estado y JSON de respuesta).
- [ ] Los nombres de los tests describen el comportamiento, no el método (`devuelve404CuandoLaHabitacionNoExiste`).
- [ ] Cada test tiene una sola razón para fallar.

## Pistas
- Mide la cobertura con tu IDE (en IntelliJ: *Run with Coverage*) y revisa **qué ramas** quedan sin cubrir, no solo el porcentaje.
- Diferencia entre test unitario (sin Spring) y test de slice (`@WebMvcTest`).
