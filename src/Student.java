import java.util.Objects;

public class Student {
    private final int id;
    private String name;
    private int age;
    private double marks;

    public Student(int id, String name, int age, double marks) {
        if (id <= 0) throw new IllegalArgumentException("Student ID must be positive.");
        setName(name);
        setAge(age);
        setMarks(marks);
        this.id = id;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getMarks() { return marks; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty.");
        if (!name.trim().matches("[\\p{L}][\\p{L} .'-]{0,49}"))
            throw new IllegalArgumentException("Name must contain letters and may include spaces, dots, apostrophes or hyphens (max 50 characters).");
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 5 || age > 100)
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        this.age = age;
    }

    public void setMarks(double marks) {
        if (!Double.isFinite(marks) || marks < 0 || marks > 100)
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        this.marks = marks;
    }

    public Student copy() {
        return new Student(id, name, age, marks);
    }

    // Pipe-separated format. Escape backslashes and pipes in names.
    public String toFileRecord() {
        String safeName = name.replace("\\", "\\\\").replace("|", "\\|");
        return id + "|" + safeName + "|" + age + "|" + marks;
    }

    public static Student fromFileRecord(String line) {
        String[] parts = splitEscaped(line);
        if (parts.length != 4) throw new IllegalArgumentException("Expected 4 fields.");
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1];
        int age = Integer.parseInt(parts[2].trim());
        double marks = Double.parseDouble(parts[3].trim());
        return new Student(id, name, age, marks);
    }

    private static String[] splitEscaped(String line) {
        java.util.List<String> parts = new java.util.ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean escaping = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escaping) {
                current.append(c);
                escaping = false;
            } else if (c == '\\') {
                escaping = true;
            } else if (c == '|') {
                parts.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
        }
        if (escaping) current.append('\\');
        parts.add(current.toString());
        return parts.toArray(new String[0]);
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Marks: %.2f",
                id, name, age, marks);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return id == other.id;
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
