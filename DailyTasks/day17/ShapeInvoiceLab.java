
import java.util.List;
import java.util.Scanner;

// Sealed interface
sealed interface Shape permits Circle, Rectangle, Triangle {
}

// Records
record Circle(double radius) implements Shape {
}

record Rectangle(double length, double width) implements Shape {
}

record Triangle(double base, double height) implements Shape {
}

public class ShapeInvoiceLab {

    // Pattern matching switch
    static double calculateArea(Shape shape) {

        return switch (shape) {
            case Circle c ->
                    Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                    r.length() * r.width();

            case Triangle t ->
                    0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Clean user input
        System.out.print("Enter your name: ");
        String name = sc.nextLine().strip();

        if (name.isBlank()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.println("Welcome, " + name);

        // Select a shape
        System.out.print("Enter shape (circle/rectangle/triangle): ");
        String choice = sc.nextLine().strip().toLowerCase();

        Shape shape;

        switch (choice) {
            case "circle":
                shape = new Circle(5);
                break;

            case "rectangle":
                shape = new Rectangle(10, 4);
                break;

            case "triangle":
                shape = new Triangle(8, 6);
                break;

            default:
                System.out.println("Invalid shape!");
                return;
        }

        double area = calculateArea(shape);

        System.out.println("Area: " + area);

        // Invoice email using text block
        String invoice = """
                Subject: Invoice Generated

                Dear %s,

                Your invoice has been generated successfully.
                Shape: %s
                Area: %.2f

                Thank you for your purchase!
                """.formatted(name, choice, area);

        System.out.println("\n" + invoice);

        // List.of() creates an immutable list
        List<String> items = List.of("Circle", "Rectangle", "Triangle");

        System.out.println("Available shapes: " + items);

        try {
            items.add("Square");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot modify List.of() list!");
            System.out.println("Exception: " + e);
        }

        sc.close();
    }
}

