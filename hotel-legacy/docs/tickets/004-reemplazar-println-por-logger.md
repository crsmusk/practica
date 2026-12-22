# 004 - Reemplazar `System.out.println` por un logger

**Tipo:** Refactor | **Dificultad:** Fácil

## Contexto
En producción nadie lee la consola estándar. Necesitamos logs con nivel y formato para
poder investigar incidencias.

## Qué se espera
- [ ] No queda ningún `System.out.println` en `src/main`.
- [ ] Se usa SLF4J (`LoggerFactory.getLogger(...)`) con el nivel adecuado.
- [ ] Los mensajes usan placeholders (`log.info("Reserva creada para {}", nombre)`), no concatenación.
- [ ] Opcional: loguear en `warn` los intentos de reserva rechazados (cuando existan, ver 006).

## Pistas
- Piensa: ¿es buena idea loguear el email o datos personales del huésped?
