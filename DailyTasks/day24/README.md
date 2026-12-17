# Day 24 – Student DTO and POST Endpoint

## Objective
Create a Student Data Transfer Object (DTO) and a REST POST endpoint with request validation using Spring Boot.

## Implementation
Use a request DTO with Jakarta Bean Validation annotations such as `@NotBlank`, `@Email`, and `@Min`. Add `@Valid` to the controller method parameter so invalid requests return HTTP 400.

## Example request
```http
POST /api/students
Content-Type: application/json
```
```json
{"name":"Anu","email":"anu@example.com","age":20}
```

## Run
Run the Spring Boot application with `mvn spring-boot:run`. Test the endpoint using Postman or curl. Try an empty name, invalid email, or age below the minimum to verify validation.
