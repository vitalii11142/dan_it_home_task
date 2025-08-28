package Task2;

import java.util.ArrayList;
import java.util.List;

class Student {
    private int id;
    private String name;
    private int age;
    private double gpa;

    public Student(int id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGpa() {
        return gpa;
    }

    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gpa=" + gpa +
                '}';
    }

    public static List<Student> addStudent(List<Student> students, Student student) {
        students.add(student);
        return students;
    }

    public static List<Student> removeStudentById(List<Student> students, int id) {
        students.removeIf(s -> s.getId() == id);
        return students;
    }

    public static Student findStudentByName(List<Student> students, String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        System.out.println("No student found with name: " + name);
        return null;
    }

    public static void printAllStudents(List<Student> students) {
        for (Student s : students) {
            System.out.println(s);
        }
    }
}

public class Program2 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Student.addStudent(students, new Student(1, "Alice", 20, 3.8));
        Student.addStudent(students, new Student(2, "Bob", 21, 3.5));
        Student.addStudent(students, new Student(3, "Charlie", 22, 3.2));
        Student.addStudent(students, new Student(4, "Diana", 19, 3.9));
        Student.addStudent(students, new Student(5, "Ethan", 23, 3.4));

        System.out.println("=== All Students ===");
        Student.printAllStudents(students);

        System.out.println("\n=== Find Student by Name ===");
        System.out.println(Student.findStudentByName(students, "Bob"));

        System.out.println("\n=== Remove Student with ID 3 ===");
        Student.removeStudentById(students, 3);
        Student.printAllStudents(students);
    }
}