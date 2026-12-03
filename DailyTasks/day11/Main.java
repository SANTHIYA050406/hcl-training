
public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        Student s1 = new Student(1, "Arun", 20, "EEE");
        Student s2 = new Student(2, "Priya", 21, "CSE");

        // Add students
        service.addStudent(s1);
        service.addStudent(s2);

        // Display students
        System.out.println("\nStudent List:");
        service.displayStudents();

        // Search student
        System.out.println("\nSearch Student:");
        System.out.println(service.findStudent(1));

        // Update student
        System.out.println("\nUpdate Student:");
        service.updateStudent(1, "Arun Kumar");

        // Delete student
        System.out.println("\nDelete Student:");
        service.deleteStudent(2);

        // Final list
        System.out.println("\nFinal Student List:");
        service.displayStudents();
    }
}
