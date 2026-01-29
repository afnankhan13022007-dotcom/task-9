import java.util.*;

/*
 * Student Management System
 * Task 9 – Collections Framework
 */

class Student {
    private int id;
    private String name;
    private int age;
    private double marks;

    public Student(int id, String name, int age, double marks) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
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

    public double getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-15s %-5d %-7.2f",
                id, name, age, marks);
    }

    // To remove duplicates using Set
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> studentList = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Sort Students by Marks");
            System.out.println("5. Remove Duplicate Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> displayStudents();
                case 3 -> searchStudent();
                case 4 -> sortStudents();
                case 5 -> removeDuplicates();
                case 6 -> System.out.println("Exiting program...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // Add student
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, age, marks);
        studentList.add(s);
        studentMap.put(id, s);

        System.out.println("Student added successfully.");
    }

    // Display students
    static void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nID    Name            Age   Marks");
        System.out.println("----------------------------------");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // Search student using HashMap
    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();

        Student s = studentMap.get(id);
        if (s != null) {
            System.out.println("\nStudent Found:");
            System.out.println("ID    Name            Age   Marks");
            System.out.println("----------------------------------");
            System.out.println(s);
        } else {
            System.out.println("Student not found.");
        }
    }

    // Sort using Comparator
    static void sortStudents() {
        studentList.sort(Comparator.comparingDouble(Student::getMarks).reversed());
        System.out.println("Students sorted by marks (Descending).");
        displayStudents();
    }

    // Remove duplicates using Set
    static void removeDuplicates() {
        Set<Student> set = new HashSet<>(studentList);
        studentList.clear();
        studentList.addAll(set);

        studentMap.clear();
        for (Student s : studentList) {
            studentMap.put(s.getId(), s);
        }

        System.out.println("Duplicate students removed.");
    }
}
