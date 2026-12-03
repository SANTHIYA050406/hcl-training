
import java.util.ArrayList;

public class SKAPTService {

    private ArrayList<Student> students = new ArrayList<>();

    // Register student
    public void registerStudent(Student student) {

        if (student == null) {
            System.out.println("Invalid student");
            return;
        }

        if (student.getId() <= 0) {
            System.out.println("Invalid student ID");
            return;
        }

        if (student.getName() == null ||
                student.getName().trim().isEmpty()) {
            System.out.println("Invalid student name");
            return;
        }

        if (findStudent(student.getId()) != null) {
            System.out.println("Student ID already exists");
            return;
        }

        students.add(student);
        System.out.println("Student registered successfully!");
    }

    // Find student
    public Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Record performance
    public void recordPerformance(int id, int theory, int practical) {

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        if (theory < 0 || theory > 100 ||
                practical < 0 || practical > 100) {
            System.out.println("Marks must be between 0 and 100");
            return;
        }

        s.setMarks(theory, practical);

        System.out.println("Performance recorded successfully!");
    }

    // Display student report
    public void displayReport(int id) {

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n----- STUDENT REPORT -----");
        s.display();
    }

    // Display all students
    public void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered");
            return;
        }

        for (Student s : students) {
            System.out.println("--------------------");
            s.display();
        }
    }
}
