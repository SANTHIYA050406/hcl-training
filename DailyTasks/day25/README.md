# Day 25 – Service Class and Constructor Injection

## Objective
Move student business logic into a service and inject it into a REST controller using constructor injection.

## Implementation
StudentService stores records in an in-memory map. StudentController receives StudentService through its constructor; field injection is not used.

## Endpoints
- POST /api/students – create a student.
- GET /api/students – list all students.

## Run
Use Java 17 and Maven: mvn spring-boot:run. Sample data resets when the application restarts.
