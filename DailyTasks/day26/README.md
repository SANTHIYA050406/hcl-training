# Day 26 – Global Exception Handler

## Objective
Handle student-not-found conditions consistently and return HTTP 404 using @RestControllerAdvice.

## Implementation
The service throws StudentNotFoundException when an ID is absent. GlobalExceptionHandler catches it and returns a JSON error response with status 404.

## Endpoints
- POST /api/students – create a student.
- GET /api/students/{id} – return a student or a 404 response.

## Run
Use Java 17 and Maven: mvn spring-boot:run. Try GET /api/students/99 to see the not-found response.
