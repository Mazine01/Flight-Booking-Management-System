# Flight Booking Management System (FBMS)

Spring Boot REST API for flight scheduling, user registration/login, and bookings. Uses MySQL + JPA, issues JWTs on login, and hashes passwords with BCrypt.

**Security status (honest):** Passwords are BCrypt-hashed and login returns a JWT, but **JWT is not enforced on requests yet** — `/auth/**`, `/admin/**`, and `/user/**` are currently `permitAll` in `SecurityConfig`. Treat this as a learning/demo API until a JWT filter and role checks are wired in.

# 1. Stack

| Category | Technology |
| --- | --- |
| Backend | Java 17, Spring Boot 3 |
| Security | Spring Security (BCrypt; JWT issued, not yet filter-enforced) |
| Persistence | MySQL + Spring Data JPA / Hibernate |
| API | REST (`/auth`, `/admin`, `/user`) |

# 2. Real API endpoints

Base URL (local): `http://localhost:8081`

| Area | Method | Path | Notes |
| --- | --- | --- | --- |
| Auth | POST | `/auth/register` | Register a USER |
| Auth | POST | `/auth/login` | Returns JWT string on success |
| Admin | POST | `/admin/flights` | Create flight |
| Admin | GET | `/admin/flights` | List flights |
| Admin | GET | `/admin/flights/{id}` | Get flight |
| Admin | PUT | `/admin/flights/{id}` | Update flight |
| Admin | DELETE | `/admin/flights/{id}` | Delete flight |
| Admin | GET | `/admin/bookings` | List all bookings |
| User | GET | `/user/flights` | List flights |
| User | POST | `/user/bookings` | Create booking |
| User | DELETE | `/user/bookings/{id}` | Cancel booking |
| User | GET | `/user/bookings/user/{userId}` | Bookings for a user |

There is no Thymeleaf dependency. Server-rendered page routes (`PageController`) are commented out; enabling them needs templates under `src/main/resources/templates` plus `spring-boot-starter-thymeleaf`.

# 3. Prerequisites

- JDK 17+
- Maven 3.9+
- A running **MySQL** instance and an empty database (default name `fbms`)

PostgreSQL is **not** configured; the app expects MySQL.

# 4. Database schema

JPA is set to `spring.jpa.hibernate.ddl-auto=none`. Create tables from:

`src/main/resources/schema.sql`

Example:

```bash
mysql -u your_user -p < src/main/resources/schema.sql
```

Tables: `users`, `flights`, `bookings`, `payments` (aligned with the JPA entities).

# 5. Configuration / secrets

Committed `application.properties` uses **local-dev placeholders** and env overrides:

| Env var | Purpose |
| --- | --- |
| `DB_URL` | JDBC URL |
| `DB_USERNAME` / `DB_PASSWORD` | MySQL credentials |
| `JWT_SECRET` | HS256 secret (≥ 32 characters) |
| `JWT_EXPIRATION_MS` | Token lifetime |
| `SERVER_PORT` | HTTP port (default `8081`) |

See `application-example.properties` and `.env.example`. Do not commit real secrets.

# 6. Build and run

```bash
mvn clean package -DskipTests
java -jar target/Fbms-0.0.1-SNAPSHOT.jar
```

App listens on **http://localhost:8081** by default.

# 7. Tests

Tests use the `test` profile and an in-memory H2 database (no MySQL required):

```bash
mvn -B test "-Dspring.profiles.active=test"
```

(`FbmsApplicationTests` also activates the `test` profile via `@ActiveProfiles`.)

# 8. CI

GitHub Actions (`.github/workflows/ci.yml`) runs `mvn -B test` with the test profile on push/PR to `main`.
