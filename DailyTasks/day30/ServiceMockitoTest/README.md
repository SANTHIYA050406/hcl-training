# Day 30 – Mock a Repository in a Service Test

## Objective
Test the service layer without connecting to a real database. Mockito creates a mock `StudentRepository`, and the test controls what the repository returns.

## What is tested
- Existing student: the service returns the student's name.
- Missing student: the service throws an `IllegalArgumentException`.
- Repository interaction: `verify()` confirms the expected repository method was called.

## Run
```bash
mvn clean test
```

Open the folder as a Maven project in IntelliJ IDEA. The tests use JUnit 5 and Mockito's `@Mock`, `@InjectMocks`, and `when()`.
