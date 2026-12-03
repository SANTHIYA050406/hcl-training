import java.util.*;
import java.util.function.*;

public class ProductService {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "Electronics", 50000, true),
                new Product(2, "Mobile", "Electronics", 20000, true),
                new Product(3, "Chair", "Furniture", 3000, false),
                new Product(4, "Table", "Furniture", 5000, true),
                new Product(5, "Mouse", "Electronics", 500, true)
        );

        // Predicate: Filter by price
        Predicate<Product> priceFilter =
                p -> p.getPrice() <= 25000;

        // Predicate: Filter by category
        Predicate<Product> categoryFilter =
                p -> p.getCategory().equals("Electronics");

        // Predicate: Filter in-stock products
        Predicate<Product> stockFilter =
                Product::isInStock;

        // Combine predicates
        Predicate<Product> finalFilter =
                priceFilter.and(categoryFilter).and(stockFilter);

        System.out.println("Filtered Products:");

        // Consumer: Print products using method reference
        Consumer<Product> printer = System.out::println;

        products.stream()
                .filter(finalFilter)
                .forEach(printer);

        // Function: Transform product name to uppercase
        Function<Product, String> nameFunction =
                Product::getName;

        Function<String, String> upperFunction =
                String::toUpperCase;

        System.out.println("\nTransformed Product Names:");

        products.stream()
                .filter(finalFilter)
                .map(nameFunction.andThen(upperFunction))
                .forEach(System.out::println);

        // Supplier: Create default product
        Supplier<Product> defaultProduct =
                () -> new Product(6, "Keyboard",
                        "Electronics", 1000, true);

        System.out.println("\nDefault Product:");

        Product p = defaultProduct.get();
        System.out.println(p);
    }
}