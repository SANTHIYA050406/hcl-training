import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class SalesAnalytics {

    private static volatile double result;

    // Generate 1000 sample orders
    public static List<Order> generateOrders() {
        List<Order> orders = new ArrayList<>();

        String[] customers = {"Arun", "Bala", "Charan", "Divya", "Ezhil"};
        String[] categories = {"Electronics", "Clothing", "Furniture"};
        String[] statuses = {"DELIVERED", "PENDING"};
        String[] productNames = {"Laptop", "Mobile", "Mouse", "Shirt", "Chair"};

        for (int i = 1; i <= 1000; i++) {
            String customer = customers[i % 5];
            String category = categories[i % 3];
            String status = statuses[i % 2];
            double amount = 500 + (i % 20) * 250;

            List<String> products = Arrays.asList(
                    productNames[i % 5],
                    productNames[(i + 1) % 5]
            );

            orders.add(new Order(
                    i, customer, category, status, amount, products
            ));
        }

        return orders;
    }

    public static void analyse(List<Order> orders) {

        // 1. Revenue by category
        Map<String, Double> revenue =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCategory,
                                Collectors.summingDouble(Order::getAmount)
                        )
                );

        System.out.println("\n1. Revenue by Category:");
        revenue.forEach((category, total) ->
                System.out.println(category + " = Rs." + total));

        // 2. Top 3 customers
        Map<String, Double> customerSpending =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(Order::getAmount)
                        )
                );

        System.out.println("\n2. Top 3 Customers:");
        customerSpending.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(3)
                .forEach(System.out::println);

        // 3. Partition orders by status
        Map<Boolean, List<Order>> partition =
                orders.stream().collect(
                        Collectors.partitioningBy(
                                order -> order.getStatus().equals("DELIVERED")
                        )
                );

        System.out.println("\n3. Orders by Status:");
        System.out.println("Delivered: " + partition.get(true).size());
        System.out.println("Not Delivered: " + partition.get(false).size());

        // 4. Average basket size
        double average =
                orders.stream()
                        .mapToInt(order -> order.getProducts().size())
                        .average()
                        .orElse(0);

        System.out.println("\n4. Average Basket Size: " + average);

        // 5. Comma-joined product list
        String productList =
                orders.stream()
                        .flatMap(order -> order.getProducts().stream())
                        .distinct()
                        .collect(Collectors.joining(", "));

        System.out.println("\n5. Product List:");
        System.out.println(productList);

        // 6. Sequential vs Parallel processing
        // Warm-up both stream types before measuring.
        runSequential(orders);
        runParallel(orders);

        long start = System.nanoTime();
        runSequential(orders);
        long sequentialTime = System.nanoTime() - start;

        start = System.nanoTime();
        runParallel(orders);
        long parallelTime = System.nanoTime() - start;

        System.out.println("\n6. Processing Time:");
        System.out.println("Sequential: " + sequentialTime / 1_000_000.0 + " ms");
        System.out.println("Parallel: " + parallelTime / 1_000_000.0 + " ms");
    }

    // CPU-heavy operation
    private static double heavyCalculation(Order order) {
        double value = order.getAmount();

        for (int i = 1; i <= 10000; i++) {
            value = Math.sqrt(value + i);
        }

        return value;
    }

    private static void runSequential(List<Order> orders) {
        result = orders.stream()
                .mapToDouble(SalesAnalytics::heavyCalculation)
                .sum();
    }

    private static void runParallel(List<Order> orders) {
        result = orders.parallelStream()
                .mapToDouble(SalesAnalytics::heavyCalculation)
                .sum();
    }
}