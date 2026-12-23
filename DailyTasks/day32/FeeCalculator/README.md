# Day 32 – Parameterized Tests for FeeCalculator

## Objective
Implement a fee calculator and test normal values, boundary values, and invalid inputs using JUnit 5 parameterized tests. The main parameterized test contains more than the required eight input/output cases.

## Fee calculation rule
- Fixed registration fee: ₹500
- Fee per credit: ₹750
- Allowed credits: 1 to 30
- Total fee = ₹500 + (credits × ₹750)

For example, a student registering for 4 credits pays ₹3,500.

## Test coverage
- **Normal cases:** Several credit counts and their expected fees.
- **Boundary cases:** Minimum valid credits (1) and maximum valid credits (30).
- **Exception cases:** Zero, negative credits, and values greater than 30 must throw IllegalArgumentException.
- **Parameterized tests:** CsvSource checks 11 fee calculation cases; ValueSource checks 6 invalid-credit cases.

## Technologies
- Java 17
- Maven
- JUnit 5

## Run the tests
Open the FeeCalculator folder as a Maven project in IntelliJ IDEA, or run this command from the project folder:

```bash
mvn clean test
```

A successful run should report all tests as passing.