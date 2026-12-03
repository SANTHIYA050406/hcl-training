
import java.util.*;
import java.util.function.*;

class Student {
    int id;
    String name;
    int marks;

    // Constructor
    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    // Display student details
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

public class StudentAssignment1 {
    public static void main(String[] args) {

        // Step 1: Create a collection of 10 students
        List<Student> students = Arrays.asList(
                new Student(101, "Arun", 85),
                new Student(102, "Bala", 45),
                new Student(103, "Divya", 92),
                new Student(104, "Kavin", 35),
                new Student(105, "Priya", 76),
                new Student(106, "Ravi", 50),
                new Student(107, "Sneha", 68),
                new Student(108, "Manoj", 40),
                new Student(109, "Karthik", 88),
                new Student(110, "Meena", 55)
        );

        // Step 2: Predicate - Check marks >= 50
        Predicate<Student> passed =
                s -> s.marks >= 50;

        // Step 3: Function - Convert student into String
        Function<Student, String> display =
                s -> s.id + " - " + s.name + " - " + s.marks;

        // Step 4: Consumer - Print the result
        Consumer<String> print =
                s -> System.out.println(s);

        // Step 5: Filter and display passed students
        System.out.println("PASSED STUDENTS");
        System.out.println("------------------------");

        students.stream()
                .filter(passed)
                .map(display)
                .forEach(print);
    }
}
