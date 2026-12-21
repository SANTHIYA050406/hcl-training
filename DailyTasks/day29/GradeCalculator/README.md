# Day 29 – Parameterized Tests for a Grade Calculator

## Objective
Create a grade calculator and use JUnit 5 parameterized tests to verify multiple mark/grade combinations with one reusable test method.

## Grade rules
- 90–100: A
- 80–89: B
- 70–79: C
- 60–69: D
- 0–59: F
- Values outside 0–100 are rejected.

## Run
Open this folder in IntelliJ as a Maven project, then run:
```bash
mvn clean test
```

The tests cover grade boundaries and invalid marks using `@ParameterizedTest` with `@CsvSource`.
