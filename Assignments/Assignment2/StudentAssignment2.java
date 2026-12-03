
import java.util.*;
import java.util.stream.*;

class Student {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

public class StudentAssignment2 {

    public static void main(String[] args) {

        // Step 1: Create student collection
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

        // Step 2: Count passed students
        long passedCount = students.stream()
                .filter(s -> s.getMarks() >= 50)
                .count();

        // Step 3: Find highest mark
        int highestMark = students.stream()
                .mapToInt(Student::getMarks)
                .max()
                .orElse(0);

        // Step 4: Calculate average mark
        double averageMark = students.stream()
                .mapToInt(Student::getMarks)
                .average()
                .orElse(0.0);

        // Step 5: Optional - Search student by ID
        int searchId = 105;

        Optional<Student> result = students.stream()
                .filter(s -> s.getId() == searchId)
                .findFirst();

        System.out.println("STUDENT SEARCH");

        result.ifPresentOrElse(
                s -> System.out.println("Student Found: " + s),
                () -> System.out.println("Student Not Found")
        );

        // Step 6: Switch expression - Assign grades
        System.out.println("\nSTUDENT GRADES");

        students.forEach(s -> {

            String grade = switch (s.getMarks() / 10) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                case 5 -> "E";
                default -> "F";
            };

            System.out.println(
                    s.getName() + " - " +
                            s.getMarks() + " - Grade " + grade
            );
        });

        // Step 7: Text block - Generate report
        String report = """
                ==================================
                      STUDENT MARKS REPORT
                ==================================
                Total Students       : %d
                Passed Students      : %d
                Highest Mark         : %d
                Average Mark         : %.2f
                ==================================
                """.formatted(
                students.size(),
                passedCount,
                highestMark,
                averageMark
        );

        System.out.println("\n" + report);
    }
}
