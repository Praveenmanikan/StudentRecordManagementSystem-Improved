import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentManager {
    private List<Student> students;
    private final FileHandling fileHandling;

    public StudentManager(FileHandling fileHandling) throws IOException {
        this.fileHandling = fileHandling;
        this.students = fileHandling.loadStudents();
        validateLoadedIds();
    }

    private void validateLoadedIds() {
        java.util.Set<Integer> ids = new java.util.HashSet<>();
        List<Student> valid = new ArrayList<>();
        for (Student student : students) {
            if (ids.add(student.getId())) valid.add(student);
            else System.err.println("Skipping duplicate student ID from file: " + student.getId());
        }
        students = valid;
    }

    public List<Student> getAllStudents() {
        List<Student> copy = new ArrayList<>();
        for (Student student : students) copy.add(student.copy());
        return Collections.unmodifiableList(copy);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student.copy();
        }
        return null;
    }

    public void addStudent(Student student) throws IOException {
        if (student == null) throw new IllegalArgumentException("Student cannot be null.");
        if (findByIdInternal(student.getId()) != null)
            throw new IllegalArgumentException("A student with this ID already exists.");

        List<Student> updated = copyStudents(students);
        updated.add(student.copy());
        commit(updated);
    }

    public void updateStudent(int id, String name, int age, double marks) throws IOException {
        List<Student> updated = copyStudents(students);
        Student target = null;
        for (Student student : updated) {
            if (student.getId() == id) { target = student; break; }
        }
        if (target == null) throw new IllegalArgumentException("Student ID not found.");

        // Validate all new values before attempting to save.
        target.setName(name);
        target.setAge(age);
        target.setMarks(marks);
        commit(updated);
    }

    public void deleteStudent(int id) throws IOException {
        List<Student> updated = copyStudents(students);
        boolean removed = updated.removeIf(student -> student.getId() == id);
        if (!removed) throw new IllegalArgumentException("Student ID not found.");
        commit(updated);
    }

    private Student findByIdInternal(int id) {
        for (Student student : students) if (student.getId() == id) return student;
        return null;
    }

    private List<Student> copyStudents(List<Student> source) {
        List<Student> copy = new ArrayList<>();
        for (Student student : source) copy.add(student.copy());
        return copy;
    }

    /**
     * Data consistency: update in-memory state only after persistence succeeds.
     * If saving throws IOException, the original in-memory list remains unchanged.
     */
    private void commit(List<Student> updated) throws IOException {
        fileHandling.saveStudents(updated);
        students = updated;
    }
}
