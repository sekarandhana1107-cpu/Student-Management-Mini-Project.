import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1. Add student");
            System.out.println("2. List students");
            System.out.println("3. Search by ID");
            System.out.println("4. Delete by ID");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": listStudents(); break;
                case "3": searchStudent(); break;
                case "4": deleteStudent(); break;
                case "0": running = false; break;
                default: System.out.println("Please choose 0, 1, 2, 3, or 4.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        if (findStudent(id) != null) {
            System.out.println("That ID is already in use.");
            return;
        }

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Course: ");
        String course = scanner.nextLine().trim();

        if (id.isEmpty() || name.isEmpty() || course.isEmpty()) {
            System.out.println("ID, name, and course are required.");
            return;
        }

        students.add(new Student(id, name, course));
        System.out.println("Student added.");
    }

    private static void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students have been added yet.");
            return;
        }
        System.out.println("\nID | Name | Course");
        System.out.println("-------------------");
        for (Student student : students) {
            System.out.println(student.id + " | " + student.name + " | " + student.course);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter student ID: ");
        Student student = findStudent(scanner.nextLine().trim());
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID: ");
        Student student = findStudent(scanner.nextLine().trim());
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        students.remove(student);
        System.out.println("Student deleted.");
    }

    private static Student findStudent(String id) {
        for (Student student : students) {
            if (student.id.equalsIgnoreCase(id)) return student;
        }
        return null;
    }

    private static class Student {
        private final String id;
        private final String name;
        private final String course;

        private Student(String id, String name, String course) {
            this.id = id;
            this.name = name;
            this.course = course;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Course: " + course;
        }
    }
}