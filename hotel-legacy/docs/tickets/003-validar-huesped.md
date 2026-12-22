# 003 - Validar los datos al crear un huésped

**Tipo:** Mejora | **Dificultad:** Fácil

## Contexto
Hoy se puede crear un huésped sin nombre y con un email inválido (`"hola"`). Esto ya
causó datos basura en producción.

## Qué se espera
- [ ] `name` es obligatorio y no puede estar vacío.
- [ ] `email` es obligatorio y debe tener formato válido.
- [ ] Si los datos son inválidos, la API responde **400 Bad Request** (no 500).
- [ ] Tests para: datos válidos, nombre vacío, email inválido.

## Pistas
- El proyecto ya incluye `spring-boot-starter-validation`.
- Investiga las anotaciones de Jakarta Validation y qué hace `@Valid` en un controlador.
- Fíjate en qué responde la API cuando falla la validación: ¿el mensaje es útil para quien consume la API?
