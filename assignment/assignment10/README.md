# Assignment 10 – SOLID Principles and Design Patterns

## 1. Single Responsibility Principle (SRP)

A class that validates input, writes to a database, and sends email has three reasons to change:
- Validation rules may change.
- Database technology or persistence rules may change.
- Email provider or message format may change.

This is an SRP violation. The refactoring separates these jobs into `UserValidator`, `UserRepository`, and `EmailSender`. `RegistrationService` only coordinates the workflow and receives its collaborators through its constructor.

### Refactored class sketch

```text
             RegistrationService
              /       |        \
             v        v         v
      UserValidator UserRepository EmailSender
       (validate)     (save)        (send)
```

## 2. Strategy Pattern

`DiscountStrategy` defines the common algorithm contract. `RegularDiscountStrategy` and `PremiumDiscountStrategy` provide interchangeable discount calculations. `DiscountService` uses the interface, so a different algorithm can be supplied without changing the service.

```text
          DiscountService
                 |
                 v
         DiscountStrategy
            /       \
           v         v
   RegularDiscount  PremiumDiscount
      (5%)             (15%)
```

## 3. Constructor Injection

`DiscountService(DiscountStrategy strategy)` receives an abstraction through its constructor. The service does not create or depend directly on either concrete strategy. This reduces coupling and makes it easier to replace implementations or provide test doubles.

## 4. Four design-pattern use cases

| Pattern | Example in this project | Appropriate use case |
|---|---|---|
| Factory | `NotificationFactory` | Select and create an email or SMS notification implementation from a requested type. |
| Adapter | `SmsNotificationAdapter` | Integrate a legacy SMS gateway whose method name/signature differs from the application's interface. |
| Repository | `UserRepository` | Keep persistence operations behind a focused interface/class so business logic does not need storage details. In a real application, this can be an interface backed by JDBC/JPA. |
| Builder | `StudentReport.Builder` | Create a report with a required student name and optional course/score/remarks without a long constructor. |

### Pattern relationship sketch

```text
Caller --> NotificationFactory --> NotificationChannel
                                      /          \
                                     v            v
                              EmailNotification  SmsNotificationAdapter
                                                       |
                                                       v
                                                LegacySmsGateway

StudentReport.Builder --build()--> StudentReport
RegistrationService --> UserRepository
```

## 5. Why not add patterns without a real need?

A pattern is a tool, not a goal. Adding abstractions, factories, builders, or extra classes when the problem is simple can increase files, indirection, and the number of concepts a developer must understand. It can make debugging and changes slower. Use a pattern when it solves an actual problem such as repeated object creation, interchangeable algorithms, incompatible APIs, or complex object construction. Prefer the simplest design that remains easy to change.

## Run the project

Requires JDK 21 and Maven. From this directory:

```bash
mvn clean package
mvn exec:java -Dexec.mainClass="com.hcl.assignment10.Main"
```

If the Exec Maven plugin is not configured, run `com.hcl.assignment10.Main` directly from IntelliJ IDEA.

## Expected demonstration

- Registration validates the input, saves the user, and sends a welcome-email message.
- A 1000.00 purchase produces 950.00 for a regular customer and 850.00 for a premium customer.
- The factory sends one email notification and one SMS through the adapter.
- The builder creates and prints a student report.

## Design rationale

The example keeps validation, persistence, and email delivery separate, while the registration service coordinates them. Strategy and constructor injection make discount algorithms replaceable. Factory centralizes notification selection, Adapter protects the application from a legacy API, Repository isolates data access, and Builder improves readability when creating a report with optional fields. These patterns are used only where they demonstrate a concrete design benefit.
