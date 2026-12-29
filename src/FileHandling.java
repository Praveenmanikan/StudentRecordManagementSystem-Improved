import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandling {
    private final Path dataFile;

    public FileHandling(String fileName) {
        this.dataFile = Paths.get(fileName).toAbsolutePath();
    }

    public List<Student> loadStudents() throws IOException {
        List<Student> students = new ArrayList<>();
        if (!Files.exists(dataFile)) return students;

        List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            if (line.trim().isEmpty()) continue;
            try {
                students.add(Student.fromFileRecord(line));
            } catch (RuntimeException ex) {
                System.err.println("Skipping invalid record at line " + lineNumber
                        + ": " + ex.getMessage());
            }
        }
        return students;
    }


    public void saveStudents(List<Student> students) throws IOException {
        Path parent = dataFile.getParent();
        if (parent != null) Files.createDirectories(parent);

      Path tempDirectory = parent != null
        ? parent
        : Paths.get(".").toAbsolutePath();
        Path tempFile = Files.createTempFile(
        tempDirectory, "students-", ".tmp");
        boolean moved = false;
        try {
            List<String> lines = new ArrayList<>();
            for (Student student : students) lines.add(student.toFileRecord());
            Files.write(tempFile, lines, StandardCharsets.UTF_8,
                    StandardOpenOption.TRUNCATE_EXISTING);

            try {
                Files.move(tempFile, dataFile,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ex) {
                Files.move(tempFile, dataFile, StandardCopyOption.REPLACE_EXISTING);
            }
            moved = true;
        } finally {
            if (!moved) Files.deleteIfExists(tempFile);
        }
    }
}
