
import java.util.*;
import java.io.*;

// 1. Generic Pair<K,V>
class Pair<K, V> {
    K key;
    V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println("Key: " + key + ", Value: " + value);
    }
}

// 2. Box<T extends Number>
class Box<T extends Number> {
    T value;

    Box(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Box Value: " + value);
    }
}

public class GenericToolkit {

    // 3. Generic max() method
    public static <T extends Comparable<T>> T max(T a, T b) {
        return (a.compareTo(b) > 0) ? a : b;
    }

    // 4. Wildcard methods
    static void displayList(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }

    static double sum(List<? extends Number> list) {
        double total = 0;

        for (Number n : list) {
            total += n.doubleValue();
        }

        return total;
    }

    // Lower bounded wildcard
    static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
    }

    public static void main(String[] args) {

        // Pair example
        Pair<Integer, String> p =
                new Pair<>(1, "Apple");
        p.display();

        // Box example
        Box<Integer> b = new Box<>(100);
        b.display();

        // Max example
        System.out.println("Maximum: " + max(10, 20));

        // Wildcard examples
        List<String> names = Arrays.asList("Ram", "Sam", "Tom");

        System.out.println("List Elements:");
        displayList(names);

        List<Integer> numbers = Arrays.asList(10, 20, 30);
        System.out.println("Sum: " + sum(numbers));

        List<Number> result = new ArrayList<>();
        addNumbers(result);
        System.out.println("Added Numbers: " + result);

        // 5. Read products.csv using try-with-resources
        System.out.println("\nReading products.csv:");

        try (BufferedReader br =
                     new BufferedReader(new FileReader("products.csv"))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }

        // 6. AutoCloseable example
        System.out.println("\nAutoCloseable Example:");

        try (MyResource r1 = new MyResource("Resource 1");
             MyResource r2 = new MyResource("Resource 2")) {

            System.out.println("Inside try block");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

// Custom AutoCloseable class
class MyResource implements AutoCloseable {

    String name;

    MyResource(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }

    public void close() {
        System.out.println(name + " closed");
    }
}
