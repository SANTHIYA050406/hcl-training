# Assignment 07 – Token-Based Authentication and Role-Based Authorization

A Java 17 / Spring Boot 3.3.5 demonstration using Spring Security and signed JWT access tokens.

## 1. Login-to-protected-request flow

```mermaid
sequenceDiagram
    participant C as Client / Postman
    participant A as Auth Controller
    participant M as AuthenticationManager
    participant U as UserDetailsService
    participant J as JWT Service
    participant F as JWT Filter
    participant S as Spring Security
    participant R as Protected Resource

    C->>A: POST /api/auth/login (username + password)
    A->>M: authenticate(credentials)
    M->>U: load user and verify BCrypt password
    U-->>M: UserDetails + roles
    M-->>A: Authentication success
    A->>J: Generate signed access token
    J-->>A: JWT (subject, roles, iat, exp, signature)
    A-->>C: 200 OK + accessToken
    C->>F: GET protected endpoint + Bearer token
    F->>J: Verify signature and expiration
    J-->>F: Valid claims / subject
    F->>U: Load current user and authorities
    U-->>F: UserDetails
    F->>S: Set authenticated SecurityContext
    S->>S: Check endpoint role/authority
    alt Authorized
        S->>R: Continue request
        R-->>C: 200 OK
    else Missing/incorrect role
        S-->>C: 403 Forbidden
    end
```

**Flow explanation:** The client submits test credentials to the public login endpoint. Spring Security checks the username and BCrypt password. After successful authentication, the server creates a signed JWT and returns it. The client sends that token in the `Authorization: Bearer <token>` header on later requests. The JWT filter verifies the signature and expiry, loads the current user, and establishes the security context. Authorization rules then decide whether the user's role can access the requested endpoint.

## 2. Endpoints and access rules

| Method | Endpoint | Access | Expected result |
|---|---|---|---|
| POST | `/api/auth/login` | Public | 200 with token; 401 for invalid credentials |
| GET | `/api/public/info` | Public | 200 without token |
| GET | `/api/student/profile` | STUDENT or ADMIN + valid token | 200; 401 without/invalid token |
| GET | `/api/admin/dashboard` | ADMIN + valid token | 200 for ADMIN; 403 for STUDENT |

The security configuration uses `permitAll()` for login/public routes, `hasRole("ADMIN")` for the admin route, and `hasAnyRole("STUDENT", "ADMIN")` for the student route. Spring's `hasRole` methods automatically use the `ROLE_` authority prefix.

## 3. Test credentials (demo only)

| Role | Username | Password |
|---|---|---|
| ADMIN | `admin` | `Admin123!` |
| STUDENT | `student` | `Student123!` |

These accounts are in-memory demonstration users, not real accounts. Passwords are encoded with BCrypt. Never reuse these credentials in a real environment.

## 4. Run the application

Requirements: JDK 17+ and Maven 3.9+.

```bash
cd Assignments/Assignment07/TokenSecurityDemo
mvn spring-boot:run
```

The included Base64 secret is for local learning only. For a real deployment, generate a unique key and supply it through the environment:

```bash
export JWT_SECRET_BASE64="$(openssl rand -base64 32)"
export JWT_EXPIRATION_MS=900000
mvn spring-boot:run
```

Do not commit production secrets. Use HTTPS and a managed secret store in deployment.

## 5. Endpoint test evidence

Import `postman/Assignment07.postman_collection.json` into Postman. Run requests in order. The login requests save the returned access token to the collection variable automatically.

Expected checks:
1. Public info without a token → **200 OK**.
2. Student login → **200 OK**, token returned.
3. Student profile with student token → **200 OK**.
4. Admin dashboard with student token → **403 Forbidden**.
5. Admin login → **200 OK**, token returned.
6. Admin dashboard with admin token → **200 OK**.
7. Student profile without token → **401 Unauthorized**.

The collection contains executable Postman assertions. Run it locally and capture screenshots of the Postman request/response and test results for submission. No live Postman run was performed as part of this repository commit.

Example login request:

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{"username":"student","password":"Student123!"}
```

Example protected request:

```http
GET http://localhost:8080/api/student/profile
Authorization: Bearer <accessToken>
```

## 6. Token expiry, signature validation, and refresh-token risks

**Expiry:** The access token expires after 900 seconds (15 minutes) by default. The JWT contains an `exp` claim. The parser rejects expired tokens. Short lifetimes reduce the period in which a stolen token can be misused. A client must authenticate again after expiry in this demo.

**Signature validation:** The server signs tokens using HMAC-SHA-256 and a secret key. During parsing, the server verifies the signature with its configured key and validates standard time claims. A changed payload, wrong key, malformed token, or expired token is rejected. JWT payloads are encoded, not encrypted; never put passwords, secrets, or sensitive personal data in claims.

**Refresh-token risks:** Refresh tokens are long-lived credentials and attractive targets for theft. Risks include replay, token leakage, weak rotation, missing revocation, and reuse after logout. A production design should use opaque high-entropy refresh tokens, store only their hashes, rotate them on every use, detect reuse, revoke token families on compromise/logout, protect them in Secure + HttpOnly + SameSite cookies where appropriate, and apply CSRF protection when cookies are used. This demo intentionally does not issue refresh tokens.

## 7. Security review checklist

See [SECURITY_REVIEW.md](SECURITY_REVIEW.md) for the review of a sample weak configuration and recommended controls.

## 8. Important implementation notes

- Stateless sessions; JWT bearer authentication.
- BCrypt password hashing.
- Separate ADMIN and STUDENT roles.
- Invalid/expired bearer tokens receive 401; authenticated users lacking a role receive 403.
- The demo uses in-memory users and a local-only development key. Replace both before production.
- CSRF is disabled because this sample is a stateless API using Authorization headers. If browser cookies are used for authentication, reassess CSRF protection.
- CORS is not opened globally; configure an explicit trusted-origin allowlist if a browser frontend is added.
