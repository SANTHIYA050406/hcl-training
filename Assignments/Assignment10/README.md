# Assignment 10 – SOLID Principles and Design Patterns

## Objective
Demonstrate the Single Responsibility Principle (SRP), Strategy, constructor injection, Factory, Adapter, Repository, and Builder patterns with a small Java 21 Student Registration application.

## Project structure
- `srp/StudentRegistrationManagerBefore.java`: intentionally flawed example that validates, persists, and sends notifications in one class.
- `validation/StudentValidator.java`: owns student validation.
- `repository/StudentRepository.java` and `InMemoryStudentRepository.java`: isolate persistence behind an interface.
- `strategy/NotificationStrategy.java`, `EmailNotification.java`, and `SmsNotification.java`: interchangeable notification algorithms.
- `strategy/StudentService.java`: receives repository, notification strategy, and validator through its constructor.
- `factory/NotificationFactory.java`: creates the requested notification implementation.
- `adapter/LegacyEmailAdapter.java`: adapts an existing `sendMail` API to `NotificationStrategy`.
- `model/Student.java`: uses a Builder for readable construction with optional fields.

## SRP analysis and refactoring
The original `StudentRegistrationManagerBefore` has three reasons to change: validation rules may change, database technology may change, and email delivery may change. These are separate responsibilities. The refactored design moves validation to `StudentValidator`, persistence to the `StudentRepository` abstraction, and message delivery to `NotificationStrategy`. The service coordinates these collaborators without owning their implementation details.

## Strategy and constructor injection
`NotificationStrategy` defines `send(recipient, message)`. Email and SMS classes implement the same contract. `StudentService` accepts this interface in its constructor, so the caller can select an algorithm without editing service code. The tests also inject a lambda implementation to verify notification behavior without a real email or SMS provider.

## Pattern use cases
| Pattern | Example use case in this project |
|---|---|
| Factory | Select and create email or SMS notification from a channel name. |
| Adapter | Wrap a legacy email API whose method is `sendMail` so it fits `NotificationStrategy`. |
| Repository | Hide storage details behind `StudentRepository`; the in-memory implementation can later be replaced by JDBC/JPA. |
| Builder | Construct a Student with several fields using readable chained calls and validation at build time. |

## Class sketches

### SRP / Repository
```text
StudentService ---> StudentValidator
       |
       +----------> StudentRepository (interface)
       |                     ^
       |                     |
       |          InMemoryStudentRepository
       |
       +----------> NotificationStrategy (interface)
```

### Strategy / Adapter
```text
             NotificationStrategy
                 ^          ^
                 |          |
        EmailNotification  SmsNotification
                 ^
                 |
        LegacyEmailAdapter ---> LegacyEmailService
```

### Factory / Builder
```text
NotificationFactory --creates--> NotificationStrategy implementation

Student.Builder --builds--> Student
```

## Why not apply patterns everywhere?
A pattern is a tool, not a goal. Adding abstractions without a real variation or integration problem creates more classes, indirection, and maintenance work. For example, a Factory is unnecessary if an application will always use one fixed implementation. Apply a pattern when it reduces coupling or makes a likely change easier; prefer the simplest design that meets current requirements.

## Run and test
Requires JDK 21 and Maven.

Run the demonstration:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.hcl.training.designpatterns.Main"
```

Or run `Main.main()` directly from IntelliJ IDEA.

Run automated tests:
```bash
mvn test
```

## Expected demonstration output
```text
EMAIL to arun@example.com: Welcome, Arun Kumar! Your registration is complete.
SMS to priya@example.com: Welcome, Priya! Your registration is complete.
LEGACY MAIL to admin@example.com: A new student registered.
Student found: true
```

## Design rationale
The design separates validation, persistence, and notification so each component has one focused reason to change. The Strategy interface and constructor injection keep the service independent of notification implementations. Factory centralizes notification selection, Adapter protects the application from a legacy API, Repository isolates data access, and Builder makes Student construction readable. These patterns are used only where they solve a concrete requirement, keeping the example extensible without adding unnecessary layers.
