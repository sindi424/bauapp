# BauApp

Backend for a small construction company: workers, construction projects and the hours
people work on them. Built with Spring Boot and PostgreSQL.

Still work in progress, the database already has tables for the construction diary, photos
and invoices, but those don't have an API yet.

## Running it

You need Java 21 and Docker.

```bash
docker compose up -d          # starts postgres on port 5432
./mvnw spring-boot:run        # starts the app on port 8080 (on Windows: mvnw.cmd)
```

The tables are created by Flyway on startup (`src/main/resources/db/migration`).

The API can be tried out in the browser with Swagger: http://localhost:8080/swagger-ui.html

Tests: `./mvnw test` (Docker has to be running, the integration tests start their own
postgres with Testcontainers)

## Project structure

Every part of the app has its own package with the same layers:

```
worker/      workers with role and hourly rate
project/     construction projects (client, address, status, budget)
timeentry/   hours a worker spent on a project
invoice/     invoice model + calculation of net, VAT and gross
common/      GlobalExceptionHandler, turns exceptions into proper error responses
```

Inside each one: `controller -> service -> repo`, with DTOs for what comes in and goes out,
so the entities are never sent directly.

## API

| Method | Path                           | Description                 |
|--------|--------------------------------|-----------------------------|
| GET    | /worker                        | all workers                 |
| POST   | /worker                        | create worker               |
| GET    | /worker/{id}                   | one worker                  |
| PUT    | /worker/{id}                   | update worker               |
| DELETE | /worker/{id}                   | delete worker               |
| GET    | /projects                      | all projects                |
| POST   | /projects                      | create project              |
| GET    | /projects/{id}                 | one project                 |
| PUT    | /projects/{id}                 | update project              |
| DELETE | /projects/{id}                 | delete project              |
| POST   | /time-entries                  | add hours (max 24 per entry)|
| GET    | /time-entries?projectId={id}   | all hours of a project      |

Wrong input (missing fields, too many hours, ...) gives a 400, something that doesn't exist a 404.

## Invoices

`InvoiceCalculator` adds up all lines (quantity x unit price), then calculates the VAT and
the gross total. Everything uses `BigDecimal` and is rounded to 2 decimals, because with
`double` you get rounding errors with money.
