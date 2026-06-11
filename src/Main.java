import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static StudentManager manager = new StudentManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Program start hote hi CSV se data load karo
        ArrayList<Student> loaded = FileHandler.loadFromFile();
        manager.getAllStudents().addAll(loaded);
        System.out.println("  ✅ " + loaded.size() + " record(s) loaded from file.");

        // Menu loop
        while (true) {
            printMenu();
            System.out.print("  Enter choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> addStudent();
                case "2" -> manager.displayAll();
                case "3" -> searchStudent();
                case "4" -> deleteStudent();
                case "5" -> {
                    System.out.println("\n  👋 Goodbye!");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("  ⚠️  Invalid choice, try again.");
            }
        }
    }

    // ── MENU ─────────────────────────────────────────
    static void printMenu() {
        System.out.println("\n  ╔══════════════════════════════════╗");
        System.out.println("  ║   STUDENT RESULT MANAGEMENT      ║");
        System.out.println("  ╠══════════════════════════════════╣");
        System.out.println("  ║  1. Add Student                  ║");
        System.out.println("  ║  2. View All Students            ║");
        System.out.println("  ║  3. Search Student               ║");
        System.out.println("  ║  4. Delete Student               ║");
        System.out.println("  ║  5. Exit                         ║");
        System.out.println("  ╚══════════════════════════════════╝");
    }

    // ── ADD ──────────────────────────────────────────
    static void addStudent() {
        System.out.println("\n  --- Add New Student ---");

        System.out.print("  Name     : ");
        String name = sc.nextLine().trim();

        System.out.print("  Roll No  : ");
        String rollNo = sc.nextLine().trim();

        double math    = getMarks("Math");
        double science = getMarks("Science");
        double english = getMarks("English");

        Student s = new Student(name, rollNo, math, science, english);
        boolean added = manager.addStudent(s);

        // Successfully add hua toh file mein bhi save karo
        if (added) {
            FileHandler.saveToFile(manager.getAllStudents());
        }
    }

    // ── SEARCH ───────────────────────────────────────
    static void searchStudent() {
        System.out.println("\n  --- Search Student ---");
        System.out.print("  Enter Roll No: ");
        String rollNo = sc.nextLine().trim();

        Student found = manager.searchByRoll(rollNo);
        if (found != null) {
            System.out.println("\n  " + "─".repeat(85));
            System.out.println("  " + found);
            System.out.println("  " + "─".repeat(85));
        } else {
            System.out.println("  ❌ Student with Roll No. " + rollNo + " not found.");
        }
    }

    // ── DELETE ───────────────────────────────────────
    static void deleteStudent() {
        System.out.println("\n  --- Delete Student ---");
        System.out.print("  Enter Roll No: ");
        String rollNo = sc.nextLine().trim();

        boolean deleted = manager.deleteByRoll(rollNo);

        // Delete hua toh updated list file mein save karo
        if (deleted) {
            FileHandler.saveToFile(manager.getAllStudents());
        }
    }

    // ── INPUT VALIDATION ─────────────────────────────
    static double getMarks(String subject) {
        while (true) {
            System.out.print("  " + subject + " Marks (0-100): ");
            try {
                double marks = Double.parseDouble(sc.nextLine().trim());
                if (marks >= 0 && marks <= 100) return marks;
                System.out.println("  ⚠️  Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Invalid input, enter a number.");
            }
        }
    }
}