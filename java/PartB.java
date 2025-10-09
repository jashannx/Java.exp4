import java.util.*;
import java.util.stream.*;

class Student {
    private int id;
    private String name;
    private double grade;

    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getGrade() { return grade; }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Grade=" + grade + "]";
    }
}

public class StudentStreamDemo {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student(1, "Alice", 9.0),
            new Student(2, "Bob", 7.5),
            new Student(3, "Charlie", 8.2),
            new Student(4, "David", 6.8)
        );

        // Filter students with grade >= 8 and sort by name
        List<Student> filteredSorted = students.stream()
            .filter(s -> s.getGrade() >= 8)
            .sorted(Comparator.comparing(Student::getName))
            .collect(Collectors.toList());

        System.out.println("Filtered and sorted students:");
        filteredSorted.forEach(System.out::println);
    }
}
