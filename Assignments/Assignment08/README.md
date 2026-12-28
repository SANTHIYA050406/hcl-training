# Assignment 08 – Unit Testing, Integration Testing and Code Quality

## Objective
Build and test a small Spring Boot student service using Java 21, Maven, JUnit 5, Mockito, MockMvc and JaCoCo.

## Included work
- JUnit 5 parameterized grade tests for 0, 49, 50, 74, 75 and 100, plus invalid values.
- Mockito service tests for found, not-found and invalid-ID behavior, including interaction verification.
- MockMvc test for GET /api/students/{id}, checking status and JSON fields.
- JaCoCo coverage configuration and Checkstyle scan configuration.
- GitHub Actions workflow to run tests and upload reports.
- Defect and quality review in QUALITY-REPORT.md.

Grade rules: 0–49 = F, 50–74 = C, 75–100 = A. Values outside 0–100 are rejected.

## Run locally
From this directory in IntelliJ Terminal or command prompt:
```bash
mvn clean verify
mvn checkstyle:check
```
Open `target/site/jacoco/index.html` for the coverage report. Surefire reports are generated in `target/surefire-reports`.

## Coverage: what it means
Coverage shows which executable lines/branches were exercised. It does not prove assertions are correct, requirements are complete, all edge cases are tested, or that defects/security problems are absent. High coverage is not equivalent to high test quality.

## Submission evidence
Test source files are committed. Surefire and JaCoCo reports are generated when Maven runs and uploaded by the GitHub Actions workflow. They are not fabricated or checked in as if the build had already run. See QUALITY-REPORT.md for the initial defect review and scan instructions.