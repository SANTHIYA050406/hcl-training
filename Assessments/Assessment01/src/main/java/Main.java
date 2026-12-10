
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        // Creating 10 student records
        List<Student> Students = List.of(

                new Student(1, "Arun", "EEE", 6, 85, 80, 90),
                new Student(2, "Priya", "CSE", 6, 90, 95, 90),
                new Student(3, "Ravi", "EEE", 6, 70, 75, 80),
                new Student(4, "Divya", "IT", 6, 88, 90, 85),
                new Student(5, "Kavin", "CSE", 6, 65, 70, 75),
                new Student(6, "Meena", "ECE", 6, 95, 92, 91),
                new Student(7, "Surya", "IT", 6, 80, 85, 80),
                new Student(8, "Anu", "CSE", 6, 85, 90, 80),
                new Student(9, "Vijay", "EEE", 6, 60, 65, 70),
                new Student(10, "Nila", "ECE", 6, 90, 95, 88)
        );

        // STEP 1: Display all students
        System.out.println("\n===== ALL STUDENTS =====");
        Students.forEach(System.out::println);

        // STEP 2: Students above 75% average
        System.out.println("\n===== STUDENTS ABOVE 75% =====");

        Predicate<Student> highScorer =
                student -> student.getAverage() > 75;

        List<Student> highPerformers = Students.stream()
                .filter(highScorer)
                .collect(Collectors.toList());

        highPerformers.forEach(System.out::println);

        // STEP 3: Sort students by average (descending)
        System.out.println("\n===== SORTED BY AVERAGE =====");

        Students.stream()
                .sorted((s1, s2) ->
                        Double.compare(s2.getAverage(), s1.getAverage()))
                .forEach(System.out::println);

        // STEP 4: Group students by department
        System.out.println("\n===== GROUP BY DEPARTMENT =====");

        Map<String, List<Student>> departmentGroups =
                Students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment));

        departmentGroups.forEach((department, students) -> {
            System.out.println(department);
            students.forEach(System.out::println);
        });

        // STEP 5: Department-wise average
        System.out.println("\n===== DEPARTMENT-WISE AVERAGE =====");

        Map<String, Double> departmentAverage =
                Students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.averagingDouble(
                                        Student::getAverage)));

        departmentAverage.forEach((department, average) ->
                System.out.println(department + " : " + average));

        // STEP 6: Find topper
        System.out.println("\n===== TOPPER =====");

        Students.stream()
                .max(Comparator.comparingDouble(Student::getAverage))
                .ifPresent(System.out::println);

        // STEP 7: Find second-highest student
        System.out.println("\n===== SECOND HIGHEST =====");

        Students.stream()
                .sorted(Comparator.comparingDouble(
                        Student::getAverage).reversed())
                .skip(1)
                .findFirst()
                .ifPresent(System.out::println);

        // STEP 8: Department-wise student count
        System.out.println("\n===== DEPARTMENT COUNT =====");

        Map<String, Long> departmentCount =
                Students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.counting()));

        departmentCount.forEach((department, count) ->
                System.out.println(department + " : " + count));

        // STEP 9: Partition passed and failed students
        System.out.println("\n===== PASSED AND FAILED =====");

        Map<Boolean, List<Student>> result =
                Students.stream()
                        .collect(Collectors.partitioningBy(
                                student -> student.getAverage() >= 75));

        System.out.println("PASSED STUDENTS:");
        result.get(true).forEach(System.out::println);

        System.out.println("FAILED STUDENTS:");
        result.get(false).forEach(System.out::println);

        // STEP 10: Overall average
        System.out.println("\n===== OVERALL AVERAGE =====");

        double overallAverage = Students.stream()
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0.0);

        System.out.println("Overall Average: " + overallAverage);

        // STEP 11: Names starting with A
        System.out.println("\n===== NAMES STARTING WITH A =====");

        Students.stream()
                .filter(student -> student.getName().startsWith("A"))
                .forEach(System.out::println);

        // STEP 12: Department-wise toppers
        System.out.println("\n===== DEPARTMENT TOPPERS =====");

        Map<String, Optional<Student>> toppers =
                Students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment,
                                Collectors.maxBy(
                                        Comparator.comparingDouble(
                                                Student::getAverage))));

        toppers.forEach((department, topper) -> {
            System.out.println("Department: " + department);
            topper.ifPresent(System.out::println);
        });

        // STEP 13: Extract student names using map()
        System.out.println("\n===== STUDENT NAMES =====");

        List<String> studentNames = Students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        studentNames.forEach(System.out::println);

    }
}
