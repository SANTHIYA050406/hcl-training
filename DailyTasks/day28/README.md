# Day 28 – Books REST API (In-Memory Storage)

## Objective
Build a REST API to manage books using Spring Boot and in-memory storage. Implement CRUD operations, query-parameter search, correct HTTP status codes, and verify requests with Postman.

## Tech Stack
- Java 17
- Spring Boot 3.3.5
- Spring Web
- Bean Validation
- Maven
- Postman

## Run the application
From this directory, execute:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`. Data is stored in a `ConcurrentHashMap`, so records are kept only while the application is running and are cleared after restart.

## API endpoints

| Method | Endpoint | Purpose | Expected response |
|---|---|---|---|
| GET | `/api/books` | List all books | 200 OK |
| GET | `/api/books/{id}` | Get one book | 200 OK / 404 Not Found |
| POST | `/api/books` | Create a book | 201 Created + `Location` header |
| PUT | `/api/books/{id}` | Replace a book | 200 OK |
| PATCH | `/api/books/{id}` | Partially update a book | 200 OK |
| DELETE | `/api/books/{id}` | Delete a book | 204 No Content |

### Search query parameters
- `GET /api/books?title=java` – match part of a title (case-insensitive).
- `GET /api/books?author=martin` – match part of an author name.
- `GET /api/books?title=java&author=martin` – apply both filters.

## Example request body
Use this JSON for POST and PUT:

```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "9780134685991"
}
```

PATCH accepts only the fields to change:

```json
{
  "title": "Effective Java, Third Edition"
}
```

Title and author are required for POST and PUT. A missing book returns 404. Deleting a book returns an empty 204 response body. The POST response includes a `Location` header pointing to the newly created resource, such as `http://localhost:8080/api/books/1`.

## Test with Postman
1. Start the application with `mvn spring-boot:run`.
2. In Postman, select **Import** and import `postman/Books-API.postman_collection.json`.
3. Run the requests in order. The collection saves the created book ID automatically and checks the create status and Location header, plus the delete status and empty response body.
4. Try search requests with title and author query parameters. Also try an unknown ID to verify the 404 response.

The collection uses `http://localhost:8080` as its base URL. No database setup is required.
