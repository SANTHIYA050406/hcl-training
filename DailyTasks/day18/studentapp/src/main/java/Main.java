
import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {

        Student s = new Student("Santhiya", 20);

        Gson gson = new Gson();

        String json = gson.toJson(s);

        System.out.println("Student JSON:");
        System.out.println(json);
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
