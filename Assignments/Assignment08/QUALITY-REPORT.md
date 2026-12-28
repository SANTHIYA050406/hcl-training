# Defect and Code-Quality Summary

## Test evidence
| Area | Test coverage |
|---|---|
| Grade calculator | JUnit 5 parameterized tests for 0, 49, 50, 74, 75, 100, -1 and 101 |
| Student service | Mockito tests for found, not-found, invalid ID and repository interaction verification |
| REST endpoint | MockMvc GET test checks HTTP 200 and JSON id/name/marks |

## Initial defect / risk review
| Finding | Severity | Explanation and action |
|---|---|---|
| StudentNotFoundException has no dedicated HTTP exception mapping | Medium | Missing student currently uses Spring default exception handling. Add @RestControllerAdvice and assert HTTP 404 in an extension. |
| Repository is an interface without a production persistence implementation | Low – demo scope | Mockito validates service behavior but does not prove database integration. |
| No authentication/authorization tests | Low – scope limitation | This exercise demonstrates controller testing, not endpoint security. |
| Grade boundaries and invalid ranges have explicit tests | Informational | The six requested boundary marks and out-of-range values are covered. |

## Static-analysis scan
Run `mvn checkstyle:check` and inspect the actual output. The Checkstyle plugin is configured not to fail the build on style violations. No scan findings are claimed before the scan has been run. Classify confirmed findings as:
- **Critical/High:** security exposure, data loss, crash, or core correctness defect.
- **Medium:** incorrect edge-case behavior, missing error handling, or meaningful maintainability risk.
- **Low:** formatting, naming, documentation, or minor maintainability issue.

## What coverage does and does not prove
JaCoCo shows executed lines and branches. Covered code can still be wrong if assertions are weak or expected behavior is incorrect. Uncovered lines identify paths not exercised by this suite; they are candidates for additional tests, not automatically defects. Coverage does not prove requirements are complete, concurrency is safe, or the application is defect-free.

## Conclusion
The committed source demonstrates parameterized unit tests, Mockito isolation and interaction checks, and a MockMvc controller test. Run `mvn clean verify` to generate Surefire and JaCoCo reports. Review uncovered paths and actual Checkstyle output before final submission.