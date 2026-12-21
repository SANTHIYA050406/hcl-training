# Security Review Checklist – Sample Weak Configuration

The following is an intentionally weak example for review. It is not used by the running application.

```java
http.csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
    .sessionManagement(session -> session
        .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED));
```

## Findings and recommended controls

| # | Potential weakness / missing control | Risk | Recommended control |
|---|---|---|---|
| 1 | Every endpoint uses `permitAll()` | Anyone can access private data or operations | Require authentication by default; explicitly allow only public routes |
| 2 | No role-based authorization | STUDENT may perform ADMIN actions | Apply least-privilege rules such as `hasRole("ADMIN")` |
| 3 | No token signature verification | Forged or modified tokens may be trusted | Verify JWT signature with a strong server-side key and a fixed allowed algorithm |
| 4 | No expiry validation / very long-lived access tokens | Stolen tokens remain useful for too long | Enforce `exp`; use short-lived access tokens |
| 5 | No password hashing | Database compromise exposes plaintext passwords | Store password hashes using BCrypt, Argon2, or another approved adaptive password hash |
| 6 | No refresh-token rotation or revocation design | Stolen refresh tokens can be replayed | Rotate, hash, revoke, and detect refresh-token reuse |
| 7 | No HTTPS requirement | Credentials and bearer tokens can be intercepted in transit | Enforce HTTPS/TLS and secure reverse-proxy settings |
| 8 | No login rate limiting / lockout strategy | Brute-force and credential-stuffing attacks | Add throttling, monitoring, and carefully designed account protection |
| 9 | No audit/security logging policy | Suspicious logins and privilege misuse may go unnoticed | Log security events without recording passwords or bearer tokens |
| 10 | CSRF disabled without considering browser cookie authentication | Cookie-authenticated browser endpoints may be vulnerable to CSRF | Keep CSRF enabled for cookie-based sessions; disable only for a properly stateless bearer-token API |
| 11 | No CORS allowlist policy | An overly broad browser policy may expose APIs to untrusted origins | Allow only required origins, methods, and headers |
| 12 | Secrets stored in source/configuration | Signing key exposure enables token forgery | Inject secrets through environment/secret manager; rotate compromised keys |

## Review conclusion

The sample configuration is unsafe because it permits all requests and has no authorization boundary. The completed demo improves this by requiring authentication for protected routes, checking roles, validating signed and expiring JWTs, hashing test passwords with BCrypt, and using stateless sessions. Production still requires persistent user management, HTTPS, secret management and rotation, rate limiting, monitoring, and a carefully designed refresh-token lifecycle.

## Submission checklist

- [x] Login-to-protected-request flow diagram (README Mermaid sequence diagram)
- [x] One public endpoint and two protected endpoints
- [x] ADMIN and STUDENT role-based authorization
- [x] Token expiry, signature validation, and refresh-token risk explanation
- [x] At least five sample configuration weaknesses with mitigations
- [x] Postman collection with automated response assertions
- [ ] Run the application and attach actual Postman screenshots as endpoint test evidence
