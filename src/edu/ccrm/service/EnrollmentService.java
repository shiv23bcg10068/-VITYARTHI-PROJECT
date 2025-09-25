// File Location: src/edu/ccrm/service/EnrollmentService.java
package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Semester;
import edu.ccrm.domain.Student;
import edu.ccrm.exception.DuplicateEnrollmentException;
import edu.ccrm.exception.MaxCreditLimitExceededException;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Handles the business logic for enrolling students in courses and recording grades.
 */
public class EnrollmentService {

    // A business rule for max credits per semester [cite: 25]
    private static final int MAX_CREDITS_PER_SEMESTER = 18;

    private final StudentService studentService;
    private final CourseService courseService;

    // This map will store grades. Outer key: studentRegNo, Inner key: courseCode, Value: Grade
    private final Map<String, Map<String, Grade>> studentGrades = new HashMap<>();

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course, applying business rules.
     * @param studentRegNo The registration number of the student.
     * @param courseCode The code of the course.
     * @throws DuplicateEnrollmentException if the student is already enrolled.
     * @throws MaxCreditLimitExceededException if the enrollment exceeds the credit limit.
     */
    public void enrollStudent(String studentRegNo, String courseCode)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException {

        // 1. Find the student and course
        Optional<Student> studentOpt = studentService.findStudentByRegNo(studentRegNo);
        Optional<Course> courseOpt = courseService.findCourseByCode(courseCode);

        if (studentOpt.isEmpty() || courseOpt.isEmpty()) {
            throw new IllegalArgumentException("Student or Course not found.");
        }
        Student student = studentOpt.get();
        Course course = courseOpt.get();

        // 2. Check for duplicate enrollment
        boolean isAlreadyEnrolled = student.getEnrolledCourses().stream()
                .anyMatch(enrolledCourse -> enrolledCourse.getCode().equalsIgnoreCase(courseCode));
        if (isAlreadyEnrolled) {
            throw new DuplicateEnrollmentException(student.getFullName() + " is already enrolled in " + course.getTitle());
        }

        // 3. Check for credit limit
        int currentCredits = calculateCurrentCredits(student, course.getSemester());
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Cannot enroll. Exceeds credit limit of " + MAX_CREDITS_PER_SEMESTER + " for the semester.");
        }

        // 4. If all checks pass, enroll the student
        student.enrollInCourse(course);
    }
    
    /**
     * Records a grade for a student in a specific course.
     * @param studentRegNo
     * @param courseCode
     * @param grade
     * @return true if the grade was recorded successfully, false otherwise.
     */
    public boolean recordGrade(String studentRegNo, String courseCode, Grade grade) {
        Optional<Student> studentOpt = studentService.findStudentByRegNo(studentRegNo);
        if (studentOpt.isEmpty()) {
            return false;
        }

        // Ensure the student is actually enrolled in the course before grading
        boolean isEnrolled = studentOpt.get().getEnrolledCourses().stream()
                .anyMatch(c -> c.getCode().equalsIgnoreCase(courseCode));

        if (isEnrolled) {
            // If the student has no grade map yet, create one
            studentGrades.computeIfAbsent(studentRegNo, k -> new HashMap<>());
            // Put the grade in the map
            studentGrades.get(studentRegNo).put(courseCode, grade);
            return true;
        }
        return false;
    }

    public Map<String, Grade> getGradesForStudent(String studentRegNo) {
        return studentGrades.getOrDefault(studentRegNo, new HashMap<>());
    }

    private int calculateCurrentCredits(Student student, Semester semester) {
        return student.getEnrolledCourses().stream()
                .filter(course -> course.getSemester() == semester)
                .mapToInt(Course::getCredits)
                .sum();
    }
}