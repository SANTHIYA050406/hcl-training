# Day 27 – OpenAPI Documentation

## Objective
Document REST endpoints using OpenAPI and expose an interactive Swagger UI page.

## Implementation
This project uses Springdoc OpenAPI. The controller uses @Tag and @Operation annotations to describe the student API.

## Verify
Run with mvn spring-boot:run. Open http://localhost:8080/swagger-ui.html. OpenAPI JSON is available at http://localhost:8080/v3/api-docs.
