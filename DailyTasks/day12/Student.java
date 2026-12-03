
public class Student {

    private int id;
    private String name;
    private String department;
    private int theoryMarks;
    private int practicalMarks;
    private boolean performanceRecorded;

    public Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.performanceRecorded = false;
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

    public void setMarks(int theory, int practical) {
        this.theoryMarks = theory;
        this.practicalMarks = practical;
        this.performanceRecorded = true;
    }

    public boolean hasPerformance() {
        return performanceRecorded;
    }

    public double getAverage() {
        return (theoryMarks + practicalMarks) / 2.0;
    }

    public String getGrade() {
        double avg = getAverage();

        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }

    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);

        if (performanceRecorded) {
            System.out.println("Theory Marks: " + theoryMarks);
            System.out.println("Practical Marks: " + practicalMarks);
            System.out.println("Average: " + getAverage());
            System.out.println("Grade: " + getGrade());
        } else {
            System.out.println("Performance: Not recorded");
        }
    }
}
