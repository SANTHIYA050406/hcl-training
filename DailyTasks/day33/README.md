# Day 33 – Parameterized Tests for a Grade Calculator

## Objective
Write parameterized unit tests for a grade calculator using JUnit 5.

## Tasks
1. Create a `GradeCalculator` class that accepts a student's marks and returns the appropriate grade.
2. Define clear grade boundaries (for example, A, B, C, D, and Fail).
3. Use JUnit 5 `@ParameterizedTest` with `@CsvSource` or `@MethodSource` to test multiple mark-and-grade combinations.
4. Include at least 8 test cases covering normal values, boundary values, the minimum and maximum marks, and invalid input.
5. Run the tests and verify that all cases pass.

## Expected Output
- GradeCalculator source code.
- Parameterized test class.
- Test execution result.

## Learning Outcome
Understand how parameterized tests reduce duplicate test code while validating multiple input/output combinations.
