import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> studentList = new ArrayList<>();

    // ── ADD ──────────────────────────────────────────
    public boolean addStudent(Student s) {
        if (isRollExists(s.getRollNo())) {
            System.out.println("  ❌ Roll No. " + s.getRollNo() + " already exists!");
            return false;
        }
        studentList.add(s);
        System.out.println("  ✅ Student added successfully!");
        return true;
    }

    // ── VIEW ALL ─────────────────────────────────────
    public void displayAll() {
        if (studentList.isEmpty()) {
            System.out.println("  ⚠️  No records found.");
            return;
        }
        System.out.println("\n  " + "─".repeat(85));
        for (Student s : studentList) {
            System.out.println("  " + s);
        }
        System.out.println("  " + "─".repeat(85));
        System.out.println("  Total Students: " + studentList.size());
    }

    // ── SEARCH ───────────────────────────────────────
    public Student searchByRoll(String rollNo) {
        for (Student s : studentList) {
            if (s.getRollNo().equalsIgnoreCase(rollNo)) {
                return s;
            }
        }
        return null;
    }

    // ── DELETE ───────────────────────────────────────
    public boolean deleteByRoll(String rollNo) {
        Student found = searchByRoll(rollNo);
        if (found != null) {
            studentList.remove(found);
            System.out.println("  ✅ Student deleted successfully!");
            return true;
        }
        System.out.println("  ❌ Roll No. " + rollNo + " not found!");
        return false;
    }

    // ── HELPERS ──────────────────────────────────────
    public boolean isRollExists(String rollNo) {
        return searchByRoll(rollNo) != null;
    }

    public ArrayList<Student> getAllStudents() {
        return studentList;
    }
}