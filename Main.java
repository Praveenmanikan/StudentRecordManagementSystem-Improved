import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager manager;
        try {
            manager = new StudentManager(new FileHandling("data/students.txt"));
        } catch (IOException ex) {
            System.err.println("Could not load student data: " + ex.getMessage());
            System.err.println("Please check file permissions and try again.");
            return;
        }

        System.out.println("Student Record Management System");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            if (choice == Integer.MIN_VALUE) {
                System.out.println("Invalid input! Please enter a number from 1 to 5.");
                continue;
            }
            try {
                switch (choice) {
                    case 1: addStudent(manager); break;
                    case 2: viewStudents(manager); break;
                    case 3: updateStudent(manager); break;
                    case 4: deleteStudent(manager); break;
                    case 5: running = false; System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid menu option. Enter a number from 1 to 5.");
                }
            } catch (IOException ex) {
                System.out.println("Save failed. No changes were applied: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Input error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View students");
        System.out.println("3. Update student");
        System.out.println("4. Delete student");
        System.out.println("5. Exit");
    }

    private static void addStudent(StudentManager manager) throws IOException {
        int id = readRequiredInt("Student ID: ");
        if (id == Integer.MIN_VALUE) return;
        String name = readRequiredText("Student name: ");
        if (name == null) return;
        int age = readRequiredInt("Age: ");
        if (age == Integer.MIN_VALUE) return;
        double marks = readRequiredDouble("Marks (0-100): ");
        if (Double.isNaN(marks)) return;

        manager.addStudent(new Student(id, name, age, marks));
        System.out.println("Student added and saved successfully.");
    }

    private static void viewStudents(StudentManager manager) {
        List<Student> students = manager.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\\nStudent records:");
        for (Student student : students) System.out.println(student);
    }

    private static void updateStudent(StudentManager manager) throws IOException {
        int id = readRequiredInt("Enter student ID to update: ");
        if (id == Integer.MIN_VALUE) return;
        String name = readRequiredText("New name: ");
        if (name == null) return;
        int age = readRequiredInt("New age: ");
        if (age == Integer.MIN_VALUE) return;
        double marks = readRequiredDouble("New marks (0-100): ");
        if (Double.isNaN(marks)) return;

        manager.updateStudent(id, name, age, marks);
        System.out.println("Student updated and saved successfully.");
    }

    private static void deleteStudent(StudentManager manager) throws IOException {
        int id = readRequiredInt("Enter student ID to delete: ");
        if (id == Integer.MIN_VALUE) return;
        manager.deleteStudent(id);
        System.out.println("Student deleted and saved successfully.");
    }

    private static int readRequiredInt(String prompt) {
        while (true) {
            int value = readInt(prompt);

            if (value == Integer.MIN_VALUE) {
                System.out.println("Please enter a valid whole number.");
                continue;
            }

            if (prompt.toLowerCase().contains("age")
                    && (value < 5 || value > 100)) {
                System.out.println("Age must be between 5 and 100.");
                continue;
            }

            if (prompt.toLowerCase().contains("id") && value <= 0) {
                System.out.println("Student ID must be positive.");
                continue;
            }

            return value;
        }
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        String input = SCANNER.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException ex) {
            return Integer.MIN_VALUE;
        }
    }

    private static double readRequiredDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();

            try {
                double value = Double.parseDouble(input);

                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a valid number.");
                    continue;
                }

                if (prompt.toLowerCase().contains("marks")
                        && (value < 0 || value > 100)) {
                    System.out.println("Marks must be between 0 and 100.");
                    continue;
                }

                return value;

            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}
