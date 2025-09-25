// File Location: src/edu/ccrm/cli/App.java (FULLY CORRECTED)
package edu.ccrm.cli;

import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;
import edu.ccrm.io.BackupService;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.service.*;

import java.io.IOException;
import java.nio.file.Files; // The missing import
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class App {

    private final Scanner scanner = new Scanner(System.in);
    
    // Services
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final TranscriptService transcriptService;
    private final ImportExportService importExportService;
    private final BackupService backupService;

    public App() {
        this.studentService = new StudentService();
        this.courseService = new CourseService();
        this.enrollmentService = new EnrollmentService(studentService, courseService);
        this.transcriptService = new TranscriptService(studentService, enrollmentService, courseService);
        this.importExportService = new ImportExportService();
        this.backupService = new BackupService();
    }

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }

    public void run() {
        System.out.println("Welcome to the Campus Course & Records Manager (CCRM)");
        
        while (true) {
            printMainMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": handleStudentMenu(); break;
                case "2": handleCourseMenu(); break;
                case "3": handleEnrollmentMenu(); break;
                case "4": handleTranscriptMenu(); break;
                case "5": handleFileMenu(); break;
                case "6": handleBackupMenu(); break;
                case "0":
                    System.out.println("Thank you for using CCRM. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }

    private void printMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Manage Students");
        System.out.println("2. Manage Courses");
        System.out.println("3. Manage Enrollment & Grades");
        System.out.println("4. View Transcripts");
        System.out.println("5. File Utilities");
        System.out.println("6. Backup Utilities");
        System.out.println("0. Exit");
    }
    
    private void handleStudentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add New Student");
        System.out.println("2. List All Students");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            System.out.print("Enter Registration No (e.g., S004): ");
            String regNo = scanner.nextLine();
            System.out.print("Enter Full Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            studentService.addStudent(new Student(regNo, name, email));
            System.out.println("Student added successfully!");
        } else if (choice.equals("2")) {
            System.out.println("\n--- List of All Students ---");
            studentService.getAllStudents().forEach(System.out::println);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void handleCourseMenu() {
        System.out.println("\n--- List of All Courses ---");
        courseService.getAllCourses().forEach(System.out::println);
    }

    private void handleEnrollmentMenu() {
        System.out.println("\n--- Enrollment & Grading ---");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Record Student Grade");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();
        
        if (choice.equals("1")) {
            System.out.print("Enter Student Registration No: ");
            String regNo = scanner.nextLine();
            System.out.print("Enter Course Code: ");
            String courseCode = scanner.nextLine();
            
            try {
                enrollmentService.enrollStudent(regNo, courseCode);
                System.out.println("Enrollment successful!");
            } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException e) {
                System.err.println("Enrollment Failed: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.err.println("Error: " + e.getMessage());
            }

        } else if (choice.equals("2")) {
            System.out.print("Enter Student Registration No: ");
            String regNo = scanner.nextLine();
            System.out.print("Enter Course Code: ");
            String courseCode = scanner.nextLine();
            System.out.print("Enter Grade (S, A, B, C, D, E, F): ");
            String gradeStr = scanner.nextLine().toUpperCase();

            try {
                Grade grade = Grade.valueOf(gradeStr);
                if (enrollmentService.recordGrade(regNo, courseCode, grade)) {
                    System.out.println("Grade recorded successfully!");
                } else {
                    System.err.println("Failed to record grade. Ensure student is enrolled in the course.");
                }
            } catch (IllegalArgumentException e) {
                System.err.println("Invalid grade entered. Please use S, A, B, etc.");
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }
    
    private void handleTranscriptMenu() {
        System.out.println("\n--- View Transcript ---");
        System.out.print("Enter Student Registration No: ");
        String regNo = scanner.nextLine();
        String transcript = transcriptService.generateTranscriptString(regNo);
        System.out.println(transcript);
    }
    
    private void handleFileMenu() {
        System.out.println("\n--- File Utilities ---");
        System.out.println("1. Export All Students to CSV");
        System.out.println("2. Import Students from CSV");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();
        
        try {
            if (choice.equals("1")) {
                Path filePath = Paths.get("students_export.csv");
                importExportService.exportStudents(studentService.getAllStudents(), filePath);
                System.out.println("Successfully exported students to " + filePath.toAbsolutePath());
            } else if (choice.equals("2")) {
                Path filePath = Paths.get("students_import.csv");
                if (!Files.exists(filePath)) {
                    System.err.println("Error: students_import.csv not found in the project root directory.");
                    return;
                }
                List<Student> importedStudents = importExportService.importStudents(filePath);
                importedStudents.forEach(studentService::addStudent);
                System.out.println("Successfully imported " + importedStudents.size() + " students from " + filePath.toAbsolutePath());
            } else {
                System.out.println("Invalid choice.");
            }
        } catch (IOException e) {
            System.err.println("An error occurred during the file operation: " + e.getMessage());
        }
    }
    
    private void handleBackupMenu() {
        System.out.println("\n--- Backup Utilities ---");
        System.out.println("Creating a backup of all .csv files...");
        try {
            Path sourceDir = Paths.get("").toAbsolutePath();
            Path backupPath = backupService.createBackup(sourceDir);
            System.out.println("Backup created successfully at: " + backupPath.toAbsolutePath());

            long size = backupService.calculateDirectorySize(backupPath);
            System.out.println("Total size of backup directory: " + size + " bytes");

        } catch (IOException e) {
            System.err.println("Backup failed: " + e.getMessage());
        }
    }
}