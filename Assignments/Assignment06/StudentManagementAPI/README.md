# Assignment 06 – Student Management REST API

## Objective
Build a Spring Boot REST service to manage student records with a layered architecture, CRUD operations, validation, centralized exception handling, and OpenAPI documentation.

## Project structure
- **controller** – receives HTTP requests and returns HTTP responses.
- **service** – contains student business logic.
- **repository** – uses Spring Data JPA to access the database.
- **entity** – maps the Student object to the database table.
- **dto** – separates incoming request data from outgoing response data.
- **exception** – contains the not-found exception and global error handler.

## Technologies
Java 17, Spring Boot 3.3.5, Spring Web, Spring Data JPA, Jakarta Bean Validation, H2 Database, and Springdoc OpenAPI.

## Run the application
1. Open this folder in IntelliJ IDEA or VS Code.
2. Make sure Java 17 and Maven are installed.
3. Run `mvn spring-boot:run`.
4. The API runs at `http://localhost:8080`.

The H2 in-memory database is used for this assignment. Data is reset when the application stops.

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/students | Create a student |
| GET | /api/students | Get all students |
| GET | /api/students/{id} | Get a student by ID |
| PUT | /api/students/{id} | Replace a student's details |
| PATCH | /api/students/{id} | Update selected student fields |
| DELETE | /api/students/{id} | Delete a student |

### Sample POST /api/students request
```json
{
  "name": "Anu",
  "email": "anu@example.com",
  "age": 20
}
```

### Sample response
```json
{
  "id": 1,
  "name": "Anu",
  "email": "anu@example.com",
  "age": 20
}
```

### Sample PATCH request
```json
{
  "age": 21
}
```

### Validation
The create and full-update requests require a non-blank name, a valid email address, and an age of at least 16. Invalid input returns HTTP 400 with field-level validation messages.

### Error handling
If a student ID does not exist, the API returns HTTP 404 with a timestamp, status, error, and message. Errors are handled centrally by `@RestControllerAdvice`.

## OpenAPI / Swagger UI
After starting the application, visit:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

Use Swagger UI to explore and execute the endpoints.
