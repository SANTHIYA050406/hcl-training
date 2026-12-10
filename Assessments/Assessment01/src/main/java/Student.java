
public class Student {

    private final int id;
    private final String name;
    private final String department;
    private final int semester;
    private final double subject1;
    private final double subject2;
    private final double subject3;

    public Student(int id, String name, String department,
                   int semester, double subject1,
                   double subject2, double subject3) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.semester = semester;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getTotalMarks() {
        return subject1 + subject2 + subject3;
    }

    public double getAverage() {
        return getTotalMarks() / 3.0;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Department: " + department +
                ", Semester: " + semester +
                ", Total: " + getTotalMarks() +
                ", Average: " + String.format("%.2f", getAverage());
    }
}
