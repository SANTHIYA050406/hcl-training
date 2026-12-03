
import java.util.*;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student student) {

        if (student == null) {
            System.out.println("Invalid student");
            return;
        }

        if (student.getId() <= 0) {
            System.out.println("Invalid ID");
            return;
        }

        if (student.getName() == null ||
                student.getName().trim().isEmpty()) {
            System.out.println("Invalid name");
            return;
        }

        if (student.getAge() <= 0) {
            System.out.println("Invalid age");
            return;
        }

        if (findStudent(student.getId()) != null) {
            System.out.println("Duplicate ID");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully");
    }

    // Display students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Search student
    public Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Update student
    public void updateStudent(int id, String name) {

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name");
            return;
        }

        s.setName(name);
        System.out.println("Student updated successfully");
    }

    // Delete student
    public void deleteStudent(int id) {

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found");
            return;
        }

        students.remove(s);
        System.out.println("Student deleted successfully");
    }
}
