# 001 - El CI está en rojo: precio mal calculado en estancias que cruzan de mes

**Tipo:** Bug | **Dificultad:** Fácil | **Prioridad:** Alta

## Contexto
Alguien reporta que una reserva del 10 de enero al 12 de febrero se cobró como si fueran
2 noches. Además, el pipeline de CI falla desde hace días y nadie lo ha mirado.

## Qué se espera
- [ ] El precio total es `precio por noche x número real de noches`, sin importar si la estancia cruza de mes o de año.
- [ ] `mvn test` pasa completo.
- [ ] No se elimina ni se debilita ningún test existente para "arreglar" el CI.

## Pistas
- Corre `mvn test` y lee **qué test falla y por qué** antes de abrir el código.
- Mira cómo se calculan las noches en `BookingService.create`. Lee la documentación de la clase que se usa ahí.
