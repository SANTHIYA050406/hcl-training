# Day 38 – SOLID Clinic

Five small examples each violate one SOLID principle. For each, identify the design issue and refactor it.

## 1. Single Responsibility Principle (SRP)

**Violation:** One class calculates an invoice, prints it, and saves it. It has multiple reasons to change.

```java
// Before
class Invoice {
    double total() { return 100.0; }
    void print() { System.out.println(total()); }
    void save() { System.out.println("Saved to database"); }
}

// After
class Invoice { double total() { return 100.0; } }
class InvoicePrinter {
    void print(Invoice invoice) { System.out.println(invoice.total()); }
}
interface InvoiceRepository { void save(Invoice invoice); }
```

**Why it is better:** Calculation, presentation, and persistence can change independently.

## 2. Open/Closed Principle (OCP)

**Violation:** Adding a new discount requires modifying the existing conditional logic.

```java
// Before
class DiscountCalculator {
    double discount(String type, double price) {
        if (type.equals("REGULAR")) return price * .05;
        if (type.equals("VIP")) return price * .20;
        return 0;
    }
}

// After
interface DiscountPolicy { double discount(double price); }
class RegularDiscount implements DiscountPolicy {
    public double discount(double price) { return price * .05; }
}
class VipDiscount implements DiscountPolicy {
    public double discount(double price) { return price * .20; }
}
class DiscountCalculator {
    double discount(DiscountPolicy policy, double price) {
        return policy.discount(price);
    }
}
```

**Why it is better:** New policies can be added as new implementations without editing the calculator.

## 3. Liskov Substitution Principle (LSP)

**Violation:** A square subclass changes the behavior expected from a rectangle whose width and height can vary independently.

```java
// Before
class Rectangle {
    protected int width, height;
    void setWidth(int width) { this.width = width; }
    void setHeight(int height) { this.height = height; }
    int area() { return width * height; }
}
class Square extends Rectangle {
    void setWidth(int width) { this.width = this.height = width; }
    void setHeight(int height) { this.width = this.height = height; }
}

// After
interface Shape { int area(); }
record RectangleShape(int width, int height) implements Shape {
    public int area() { return width * height; }
}
record SquareShape(int side) implements Shape {
    public int area() { return side * side; }
}
```

**Why it is better:** Both shapes implement the area contract without surprising inherited setter behavior.

## 4. Interface Segregation Principle (ISP)

**Violation:** A basic printer is forced to implement scan and fax methods it does not support.

```java
// Before
interface Machine {
    void print();
    void scan();
    void fax();
}

// After
interface Printer { void print(); }
interface Scanner { void scan(); }
interface Fax { void fax(); }
class BasicPrinter implements Printer {
    public void print() { System.out.println("Printing"); }
}
class MultiFunctionPrinter implements Printer, Scanner, Fax {
    public void print() { System.out.println("Printing"); }
    public void scan() { System.out.println("Scanning"); }
    public void fax() { System.out.println("Faxing"); }
}
```

**Why it is better:** Classes depend only on capabilities they actually use.

## 5. Dependency Inversion Principle (DIP)

**Violation:** A high-level order service creates and depends directly on a concrete MySQL implementation.

```java
// Before
class MySqlOrderRepository {
    void save() { System.out.println("Saved in MySQL"); }
}
class OrderService {
    private final MySqlOrderRepository repository = new MySqlOrderRepository();
    void placeOrder() { repository.save(); }
}

// After
interface OrderRepository { void save(); }
class MySqlOrderRepository implements OrderRepository {
    public void save() { System.out.println("Saved in MySQL"); }
}
class OrderService {
    private final OrderRepository repository;
    OrderService(OrderRepository repository) { this.repository = repository; }
    void placeOrder() { repository.save(); }
}
```

**Why it is better:** High-level business logic depends on an abstraction. The implementation can be replaced with another database or a test double.

## Summary

| Principle | Violation | Refactoring |
|---|---|---|
| SRP | One class has unrelated responsibilities | Split by responsibility |
| OCP | New behavior requires editing conditionals | Add implementations behind an interface |
| LSP | Subtype breaks the parent's expected behavior | Use substitutable contracts |
| ISP | Clients implement unused methods | Split large interfaces |
| DIP | High-level code constructs concrete dependencies | Inject abstractions |

## Design rationale

SOLID principles reduce coupling and make code easier to test, extend, and maintain. The refactored examples introduce abstractions only where they clarify a real responsibility or variation point. Avoid creating interfaces and classes without a practical need.
