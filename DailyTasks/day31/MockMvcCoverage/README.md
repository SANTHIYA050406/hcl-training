# Day 31 – MockMvc Test and Code Coverage

## Objective
Write a MockMvc test for a REST endpoint, generate a JaCoCo coverage report, and identify code that the tests did not execute.

## Endpoint
- `GET /api/greeting?name=Santhiya`
- Expected response: `Hello, Santhiya!`
- If the name is missing or blank, the controller returns `Hello, Guest!`.

## Run tests and generate coverage
```bash
mvn clean test
```

After the build, open `target/site/jacoco/index.html` in a browser to view the coverage report.

## Explain uncovered lines
The test currently checks the greeting when a name is supplied. The fallback condition for a missing or blank name is not exercised, so that branch can appear as uncovered in JaCoCo. Add tests for a missing name and a blank name to cover those paths.

## Evidence to submit
Capture:
1. The passing MockMvc test result from IntelliJ or the Maven terminal.
2. The JaCoCo report summary.
3. The controller coverage view showing the uncovered fallback branch, plus a short explanation.

MockMvc performs HTTP request/response testing without starting a real server.
