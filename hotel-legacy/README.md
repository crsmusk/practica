# hotel-legacy

API REST para gestionar habitaciones, huéspedes y reservas de un hotel.

> **Bienvenido al equipo.** Este proyecto lo escribió alguien que ya no está en la empresa.
> Funciona "más o menos", tiene pocos tests y deudas técnicas. Tu trabajo es ir resolviendo
> los tickets de `docs/tickets/` sin romper lo que ya funciona.

## Stack

- Java 17
- Spring Boot 3.3 (Web, Data JPA, Validation)
- Base de datos H2 en memoria (se borra cada vez que reinicias)
- Maven
- JUnit 5 + Mockito

## Cómo levantarlo (onboarding)

1. Instala JDK 17 y abre el proyecto en IntelliJ IDEA (trae Maven incluido).
2. Compila y corre los tests: `mvn test`
3. Arranca la app: `mvn spring-boot:run` (o ejecuta `HotelLegacyApplication` desde el IDE)
4. Prueba que responde: `curl http://localhost:8080/api/rooms`
5. Consola de la base de datos: http://localhost:8080/h2-console
   (JDBC URL `jdbc:h2:mem:hoteldb`, usuario `sa`, sin contraseña)

Al arrancar se cargan 3 habitaciones y 2 huéspedes de ejemplo (`DataSeeder`).

## Estructura

```
controller/   Endpoints REST
service/      Lógica de negocio
repository/   Acceso a datos (Spring Data JPA)
model/        Entidades JPA
dto/          Objetos de entrada
config/       Configuración y datos de ejemplo
```

## Documentación

- `docs/PROCESO.md`: cómo trabajar (ramas, commits, PR, dailies)
- `docs/API.md`: ejemplos de endpoints con curl
- `docs/tickets/`: tu backlog
