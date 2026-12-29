# Student Record Management System

A beginner-friendly Java console application demonstrating OOP, encapsulation, `ArrayList`, CRUD operations, input validation, and file-based persistence.

## Requirements
- JDK 8 or later
- IntelliJ IDEA, Eclipse, or command line

## Project structure
```text
StudentRecordManagementSystem/
├── src/
│   ├── Main.java
│   ├── Student.java
│   ├── StudentManager.java
│   └── FileHandling.java
├── data/                 # Created automatically when data is saved
└── README.md
```

## Run in IntelliJ IDEA
1. Extract the ZIP file.
2. Open the extracted `StudentRecordManagementSystem` folder in IntelliJ IDEA.
3. Open `src/Main.java`.
4. Click the green Run icon beside `main`.

## Run using terminal

From the project folder:

```bash
javac -d out src/*.java
java -cp out Main
```

## Features
- Add, view, update, and delete student records.
- Prevent duplicate or non-positive student IDs.
- Validate names, ages (5–100), and marks (0–100).
- Keep running when a user enters invalid menu input.
- Load records from `data/students.txt`.
- Skip malformed records and duplicate IDs while loading.
- Save through a temporary file, then replace the data file.
- Update in-memory records only after a successful save. If saving fails, the previous in-memory data remains unchanged.

## Data format
Each record is stored as:
```text
studentId|name|age|marks
```

## Manual test checklist
1. Add a valid student and restart the application; confirm the record remains.
2. Try an empty name, invalid age, and marks below 0 or above 100.
3. Try adding an existing student ID.
4. Enter letters at the menu; confirm the program continues.
5. Try updating or deleting a non-existing ID.
6. Temporarily make the `data` folder unwritable (or change the data path to an invalid location) and attempt a save; confirm no success message appears and the existing in-memory records remain unchanged.
7. Add a malformed line manually to `data/students.txt`; confirm it is skipped with a warning.
