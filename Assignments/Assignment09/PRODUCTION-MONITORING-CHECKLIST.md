# Production Monitoring Checklist

Use this checklist before and after a production release. Record the owner, check time, observed value, and follow-up action for each item.

## Availability and health
- [ ] Application health endpoint `/actuator/health` returns UP.
- [ ] External uptime monitoring checks the public endpoint from outside the hosting environment.
- [ ] Configure an alert for repeated failed health checks and service downtime.
- [ ] Verify readiness before routing traffic and liveness during operation.

## Performance
- [ ] Monitor request count, response-time percentiles (p50, p95, p99), and throughput.
- [ ] Set response-time objectives and alert when thresholds are breached.
- [ ] Track JVM heap, garbage collection pauses, CPU, memory, and thread usage.
- [ ] Monitor database connection-pool usage and slow queries when a database is added.

## Errors and logs
- [ ] Track HTTP 4xx and 5xx rates and alert on unusual increases.
- [ ] Use structured logs with timestamp, severity, service name, and request ID.
- [ ] Confirm a request ID is consistent across all logs for one request.
- [ ] Review recurring exceptions and validation failures; avoid logging request bodies.
- [ ] Retain logs centrally with access controls and an approved retention period.

## Security and privacy
- [ ] Confirm passwords, access tokens, API keys, session IDs, and secrets never appear in logs.
- [ ] Avoid logging unnecessary personal or sensitive information.
- [ ] Restrict access to dashboards, metrics, and log storage.
- [ ] Keep Actuator endpoints behind network controls or authentication in production.
- [ ] Review dependencies, patch vulnerabilities, and rotate exposed credentials.

## Recovery and operations
- [ ] Verify backups and periodically test restoration where persistent data exists.
- [ ] Document on-call ownership, escalation contacts, and incident procedures.
- [ ] Test alert delivery and define runbooks for common failures.
- [ ] Review capacity trends and scaling limits.
- [ ] Revisit thresholds, dashboards, and the checklist after incidents and releases.
