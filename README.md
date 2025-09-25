# VITYARTHI-PROJECT

## Overview

**VITYARTHI-PROJECT** is a Campus Course & Records Manager (CCRM) written in Java. It is designed to help educational institutions manage students, courses, enrollments, grades, transcripts, and file backups efficiently from the command line.

## Features

- **Student Management:** Add, list, import, and export student records.
- **Course Management:** View and manage course offerings.
- **Enrollment & Grading:** Enroll students in courses, enforce credit limits, and record grades.
- **Transcript Generation:** Generate formatted academic transcripts and calculate GPA.
- **File Utilities:** Import/export student data in CSV format.
- **Backup Utilities:** Create timestamped backups of CSV data and calculate backup directory size.
- **Exception Handling:** Custom exceptions for duplicate enrollments and credit limit violations.
- **Object-Oriented Design:** Uses inheritance, encapsulation, abstraction, and polymorphism.

## Project Structure

```
src/
  edu/
    ccrm/
      cli/         # Command-line interface (App.java)
      domain/      # Core domain classes (Student, Course, Instructor, etc.)
      exception/   # Custom exceptions
      io/          # Import/export and backup services
      service/     # Business logic services
students_export.csv
students_import.csv
backups/
  backup_<timestamp>/
    students_export.csv
    students_import.csv
```

## Getting Started

### Prerequisites

- Java 11 or higher

### Running the Application

1. **Compile the project:**
   ```sh
   javac -d out src/edu/ccrm/cli/App.java
   ```

2. **Run the application:**
   ```sh
   java -cp out edu.ccrm.cli.App
   ```

3. **Follow the on-screen menu** to manage students, courses, enrollments, grades, transcripts, and backups.

### Importing/Exporting Students

- To **export** students: Choose "File Utilities" > "Export All Students to CSV".
- To **import** students: Place your CSV file as `students_import.csv` in the project root, then choose "File Utilities" > "Import Students from CSV".

### Backups

- Use the "Backup Utilities" menu to create timestamped backups of all CSV files in the project root. Backups are stored in the `backups/` directory.

## Example CSV Format

```
S101,John Doe,john.doe@example.com
S102,Jane Smith,jane.smith@example.com
```

## Credits

- Developed as a demonstration of Java OOP, file I/O, and CLI application design.

---

*For any issues or suggestions, please open an issue or submit a pull request.*# VITYARTHI-PROJECT
# VITYARTHI-PROJECT
