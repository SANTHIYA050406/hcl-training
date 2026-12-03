
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {

        SKAPTService service = new SKAPTService();

        int choice;

        do {
            System.out.println("\n===== SKAPT SYSTEM =====");
            System.out.println("1. Register Student");
            System.out.println("2. Record Performance");
            System.out.println("3. View Student Report");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    int id = readInt("Enter Student ID: ");

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    Student s = new Student(id, name, dept);
                    service.registerStudent(s);
                    break;

                case 2:
                    int sid = readInt("Enter Student ID: ");

                    int theory = readInt("Enter Theory Marks: ");

                    int practical = readInt("Enter Practical Marks: ");

                    service.recordPerformance(sid, theory, practical);
                    break;

                case 3:
                    int searchId = readInt("Enter Student ID: ");
                    service.displayReport(searchId);
                    break;

                case 4:
                    service.displayAllStudents();
                    break;

                case 5:
                    System.out.println("Thank you for using SKAPT!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
