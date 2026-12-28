# Day 35 – MockMvc REST Test and Code Coverage Report

## Objective
Test a REST endpoint using MockMvc and measure the application's test coverage.

## Part A – MockMvc Test
1. Use an existing Spring Boot REST controller (or create a small sample endpoint).
2. Write at least one MockMvc test using `@WebMvcTest` or an appropriate Spring test configuration.
3. Send a request with `mockMvc.perform(...)`.
4. Assert the HTTP status and at least one response detail, such as JSON content or a response field.
5. Run the test and confirm that it passes.

## Part B – Generate and Review Coverage
1. Add and configure the JaCoCo Maven plugin if it is not already configured.
2. Run the test suite and generate the coverage report with Maven.
3. Open the generated JaCoCo HTML report (normally under `target/site/jacoco/index.html`).
4. Identify lines or branches that were not executed.
5. Explain why they are uncovered and add suitable tests where practical.

## Expected Output
- MockMvc test class and successful test result.
- JaCoCo HTML coverage report.
- Short notes identifying uncovered lines/branches and how they could be covered.

## Learning Outcome
Understand controller-level testing with MockMvc and how code coverage helps identify untested application paths.
