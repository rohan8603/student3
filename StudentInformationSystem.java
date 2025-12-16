import java.util.Scanner;
import java.util.ArrayList;

class Main {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public Main(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        setAge(age);
        setGrade(grade);
        this.studentId = studentId;
        this.contact = contact;
    }

    // Getters
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    public String getStudentId() { return studentId; }
    public String getContact() { return contact; }

    // Setters
    public void setName(String name) { this.name = name; }

    public void setAge(int age) {
        if (age > 0)
            this.age = age;
        else
            System.out.println("Age must be positive!");
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100)
            this.grade = grade;
        else
            System.out.println("Grade must be between 0 and 100!");
    }

    public void setContact(String contact) { this.contact = contact; }

    public void displayInfo() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Grade      : " + grade);
        System.out.println("Contact    : " + contact);
        System.out.println("-".repeat(30));
    }
}

public class StudentInformationSystem {
    private static ArrayList<Main> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT INFORMATION SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using the system!");
                }
                default -> System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }

    private static void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Age: ");
        int age = scanner.nextInt();

        System.out.print("Grade: ");
        double grade = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Contact: ");
        String contact = scanner.nextLine();

        students.add(new Main(name, age, grade, id, contact));
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found!");
            return;
        }

        System.out.printf("%-10s %-15s %-5s %-7s %-15s%n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-".repeat(55));

        for (Main s : students) {
            System.out.printf("%-10s %-15s %-5d %-7.2f %-15s%n",
                    s.getStudentId(), s.getName(),
                    s.getAge(), s.getGrade(), s.getContact());
        }
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        for (Main s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                s.displayInfo();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine();

        for (Main s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                System.out.print("New Name: ");
                s.setName(scanner.nextLine());

                System.out.print("New Age: ");
                s.setAge(scanner.nextInt());

                System.out.print("New Grade: ");
                s.setGrade(scanner.nextDouble());
                scanner.nextLine();

                System.out.print("New Contact: ");
                s.setContact(scanner.nextLine());

                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();

        for (Main s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
}
