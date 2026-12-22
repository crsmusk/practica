# Cómo trabajamos

## Flujo de cada ticket

1. Lee el ticket completo. Si algo no está claro, **escribe tus preguntas antes de tocar código**.
2. Mueve el ticket a *In Progress* y actualiza `main`: `git checkout main && git pull`.
3. Crea una rama desde `main`: `git checkout -b bugfix/1-room-not-found`
   - `feature/<n>-descripcion-corta` para funcionalidades
   - `bugfix/<n>-descripcion-corta` para errores
   - `chore/<n>-...` para refactors y tareas técnicas
4. **Reproduce el problema primero** (curl, test o debugger). Si no lo reproduces, no lo has entendido.
5. Haz el cambio más pequeño que cumpla los criterios de aceptación. No arregles "de paso" otras cosas.
6. Escribe o ajusta tests. Corre `mvn test` completo, no solo el tuyo.
7. Commits pequeños y claros: `fix: devolver 404 cuando la habitación no existe (#1)`.
8. Sube la rama y abre un Pull Request con la plantilla. Enlaza el issue con `Closes #1`.
9. Revisa tu propio diff en GitHub como si fuera de otra persona.
10. Responde los comentarios de revisión con cambios o con una explicación. Luego haz merge.

## Definition of Done

- Cumple todos los criterios de aceptación
- Tests nuevos o ajustados, y el CI en verde
- Sin `System.out.println`, código comentado ni TODOs sueltos
- El PR explica qué, por qué y cómo probarlo

## Cómo pedir ayuda (muy importante)

Antes de preguntar, prepara estas cuatro cosas:
1. Qué intentas lograr
2. Qué esperabas que pasara y qué pasó (con el error completo)
3. Qué ya probaste
4. Dónde crees que está el problema (clase y método)

Pregunta cuando lleves ~30 minutos atascado, no después de 3 horas.

## Daily (escríbelo cada día, aunque trabajes solo)

```
Ayer: ...
Hoy: ...
Bloqueos: ...
```

## Leer un stack trace

Empieza por la **primera línea** (el tipo de excepción y el mensaje) y luego busca
la primera línea que mencione **tu código** (`com.example.hotel...`). Ahí empieza la pista.
