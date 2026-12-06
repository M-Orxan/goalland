# GoalLand

Football field reservation system — Spring Boot 3.5, Java 21, PostgreSQL, Flyway, Gradle.

## Run locally

```bash
docker compose up -d        # PostgreSQL 16 on localhost:5432
./gradlew bootRun           # Windows: gradlew.bat bootRun
```

| Variable | Default |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/goalland` |
| `DB_USERNAME` / `DB_PASSWORD` | `goalland` / `goalland` |
| `SERVER_PORT` | `8080` |

## Build and test

```bash
./gradlew build
```

## Dependencies enabled later

`build.gradle` contains commented-out dependencies for later phases:
Spring Security (phase 6), Actuator and springdoc-openapi (phase 8), Thymeleaf (phase 9).
