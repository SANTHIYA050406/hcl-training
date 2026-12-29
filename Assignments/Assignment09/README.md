# Assignment 09 – SLF4J Logging and Production Monitoring

## Objective
Add useful application logging to a Spring Boot service, choose appropriate severity levels, trace requests with a correlation ID, protect sensitive information, and prepare a production monitoring checklist.

## Technologies
- Java 17 or later (Java 21 is supported)
- Spring Boot 3.4.2
- SLF4J with Spring Boot's default Logback implementation
- Spring Web, Bean Validation, and Actuator
- Maven

## Project structure
```text
Assignment09/
├── pom.xml
├── README.md
├── PRODUCTION-MONITORING-CHECKLIST.md
└── src/
    └── main/
        ├── java/com/hcl/training/logging/
        │   ├── LoggingMonitoringApplication.java
        │   ├── RequestCorrelationFilter.java
        │   ├── EventRequest.java
        │   ├── EventController.java
        │   ├── EventService.java
        │   └── GlobalExceptionHandler.java
        └── resources/application.properties
```

## 1. SLF4J logging
SLF4J is the logging facade used by the application. Spring Boot configures Logback as the default logging implementation, so no separate logging dependency is required. Each class obtains a logger using `LoggerFactory.getLogger(...)`.

## 2. Log-level decisions

| Situation | Level | Reason |
|---|---|---|
| Application started | INFO | Important lifecycle event |
| Request accepted / operation completed | INFO | Normal operational event |
| Invalid request data | WARN | Client supplied invalid input; service remains available |
| Unexpected service failure | ERROR | Operation failed and needs investigation |
| Detailed diagnostic information | DEBUG | Useful during troubleshooting; normally disabled in production |

TRACE is reserved for very detailed diagnostics and should be enabled only temporarily when needed.

## 3. Request/correlation identifier
`RequestCorrelationFilter` reads `X-Request-ID`. It accepts only 1–64 safe alphanumeric, dot, underscore, or hyphen characters; otherwise it creates a UUID. The ID is placed in SLF4J MDC, returned in the response header, and included in the console log pattern. MDC is cleared in a finally block so identifiers cannot leak between requests handled by the same thread.

## 4. Sensitive-data review
The sample logs event type, request method, response status, duration, validation field names, and a request ID. It does not log request bodies, descriptions, passwords, tokens, authorization headers, or exception messages. The generic error response also avoids exposing internal exception details. In production, review logging statements and centralized log access/retention policies before release.

## 5. Run the application
From this directory, run:

```bash
mvn clean spring-boot:run
```

Build a jar:

```bash
mvn clean package
java -jar target/assignment09-logging-monitoring-1.0.0.jar
```

Java 21 users can run these commands without changing the configured Java version; the project targets Java 17 bytecode for compatibility.

## 6. Try the endpoints

Health check:

```bash
curl http://localhost:8080/actuator/health
```

Successful event:

```bash
curl -i -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -H "X-Request-ID: demo-req-001" \
  -d '{"eventType":"STUDENT_CREATED","description":"Sample event"}'
```

Validation failure (missing event type):

```bash
curl -i -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -d '{"eventType":"","description":"Sample event"}'
```

Controlled service-failure demonstration:

```bash
curl -i -X POST http://localhost:8080/api/events \
  -H "Content-Type: application/json" \
  -H "X-Request-ID: demo-failure-001" \
  -d '{"eventType":"SIMULATE_FAILURE","description":"Failure demonstration"}'
```

The failure example is intentionally included to demonstrate ERROR logging and a safe generic response. Do not expose a public failure trigger in a real production service.

## 7. Monitoring checklist
See [PRODUCTION-MONITORING-CHECKLIST.md](PRODUCTION-MONITORING-CHECKLIST.md) for availability, performance, error rates, logs, security, recovery, and operational checks.

## Expected result
- Startup and normal operations produce INFO logs.
- Invalid input produces a WARN log containing field names and request ID, not submitted values.
- Unexpected failures produce an ERROR log with request ID and exception type, without returning internal details to the client.
- Log lines contain the same request ID for a request.
- Actuator health is available at `/actuator/health`.
