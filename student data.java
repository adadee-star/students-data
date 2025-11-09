import java.util.*;

// Simple Student class (no public modifier so this can live in a file named with spaces)
class Student {
    int id;
    String name;
    int age;
    double gpa;

    Student(int id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-4d %4.2f", id, name, age, gpa);
    }
}

// Runner class with main method
class StudentDataApp {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        // sample data
        students.add(new Student(1, "Alice Johnson", 20, 3.75));
        students.add(new Student(2, "Bob Smith", 21, 3.40));
        students.add(new Student(3, "Carol Lee", 19, 3.90));
        students.add(new Student(4, "David Kim", 22, 3.10));

        // header
        System.out.println("ID   Name                 Age  GPA");
        System.out.println("------------------------------------");

        // display
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
