// File Location: src/edu/ccrm/service/StudentService.java
package edu.ccrm.service;

import edu.ccrm.domain.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages all business logic related to Students.
 */
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    public StudentService() {
        initializeSampleStudents();
    }

    /**
     * Adds a new student.
     * @param student The student to add.
     * @return true if added, false if a student with the same registration number exists.
     */
    public boolean addStudent(Student student) {
        if (findStudentByRegNo(student.getRegNo()).isPresent()) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Finds a student by their registration number.
     * @param regNo The registration number to search for.
     * @return An Optional containing the Student if found.
     */
    public Optional<Student> findStudentByRegNo(String regNo) {
        for (Student student : students) {
            if (student.getRegNo().equalsIgnoreCase(regNo)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    /**
     * Returns a list of all students.
     * @return A list of students.
     */
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    // --- Private helper to create dummy data ---
    private void initializeSampleStudents() {
        students.add(new Student("S001", "Alice Johnson", "alice@example.com"));
        students.add(new Student("S002", "Bob Smith", "bob@example.com"));
        students.add(new Student("S003", "Charlie Brown", "charlie@example.com"));
    }
}