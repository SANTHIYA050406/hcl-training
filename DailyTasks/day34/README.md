# Day 34 – Mock a Repository in a Service Test

## Objective
Test a service class independently by mocking its repository dependency.

## Tasks
1. Create or use an entity, repository interface, and service class (for example, Student).
2. Write a unit test for the service using JUnit 5 and Mockito.
3. Create the repository mock with `@Mock` and inject it into the service with `@InjectMocks` (or use Mockito's extension).
4. Stub repository methods with `when(...).thenReturn(...)`.
5. Verify service results and interactions using assertions and `verify(...)`.
6. Include a case where the repository returns an empty result or the requested record is not found.

## Expected Output
- Service implementation.
- Mockito-based service test.
- Passing test execution result.

## Learning Outcome
Understand how mocking isolates business logic from database access and makes service tests fast and predictable.
