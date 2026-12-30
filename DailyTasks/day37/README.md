# Day 37 – Books API Observability

## Features
- Structured JSON logs to console and a rolling JSON file.
- A servlet filter accepts a safe `X-Correlation-ID` or creates a UUID, places it in SLF4J MDC, and returns it in the response header. MDC is always cleared after the request.
- Email addresses are masked before the sample service logs them. The Logstash encoder also masks the structured JSON field named `contactEmail`.
- Size-and-time-based rolling files: 10 MB per file, 14 days retained, 200 MB total cap.
- Spring Boot Actuator exposes `/actuator/health` and `/actuator/metrics`.
- `BookHealthIndicator` reports the book component status and current stored-book count.

## Run
Requires JDK 21 and Maven:
```bash
mvn spring-boot:run
```

## Try the API
```bash
curl -i -H "Content-Type: application/json" -H "X-Correlation-ID: demo-123" -d '{"title":"Clean Code","author":"Robert Martin","contactEmail":"reader@example.com"}' http://localhost:8080/api/books
curl http://localhost:8080/api/books
curl http://localhost:8080/actuator/health
curl http://localhost:8080/actuator/metrics
curl http://localhost:8080/actuator/metrics/http.server.requests
```
Check the response header for `X-Correlation-ID` and inspect `logs/books-api.json`. Emails in log fields are masked; do not log request bodies, passwords, access tokens, or raw personal data.

## Notes
The example uses in-memory storage to keep the observability exercise focused. For production, restrict detailed health output and Actuator exposure, protect management endpoints, and consider a persistent repository. Correlation IDs are validated to avoid log injection. The filter removes MDC state in a `finally` block so request data does not leak between reused server threads.
