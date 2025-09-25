// File Location: src/edu/ccrm/service/TranscriptService.java
package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Grade;
import edu.ccrm.domain.Student;
import java.util.Map;
import java.util.Optional;

/**
 * Generates student transcripts and calculates GPA.
 */
public class TranscriptService {
    private final StudentService studentService;
    private final EnrollmentService enrollmentService;
    // We need CourseService to get course credit details for GPA calculation
    private final CourseService courseService;

    public TranscriptService(StudentService studentService, EnrollmentService enrollmentService, CourseService courseService) {
        this.studentService = studentService;
        this.enrollmentService = enrollmentService;
        this.courseService = courseService;
    }

    /**
     * Calculates the Grade Point Average (GPA) for a student.
     * GPA = Sum of (Grade Points * Course Credits) / Sum of Total Credits
     * @param studentRegNo The student's registration number.
     * @return The calculated GPA.
     */
    public double calculateGPA(String studentRegNo) {
        Map<String, Grade> grades = enrollmentService.getGradesForStudent(studentRegNo);
        if (grades.isEmpty()) {
            return 0.0;
        }

        double totalPoints = 0;
        int totalCredits = 0;

        for (Map.Entry<String, Grade> entry : grades.entrySet()) {
            String courseCode = entry.getKey();
            Grade grade = entry.getValue();

            // Find the course to get its credits
            Optional<Course> courseOpt = courseService.findCourseByCode(courseCode);
            if (courseOpt.isPresent()) {
                int credits = courseOpt.get().getCredits();
                totalPoints += grade.getGradePoints() * credits;
                totalCredits += credits;
            }
        }

        if (totalCredits == 0) {
            return 0.0;
        }
        // Round to 2 decimal places
        return Math.round((totalPoints / totalCredits) * 100.0) / 100.0;
    }

    /**
     * Generates a formatted string representing a student's transcript.
     * This demonstrates polymorphism by using student.getDetails() and toString() overrides.
     * @param studentRegNo The student's registration number.
     * @return A formatted transcript string.
     */
    public String generateTranscriptString(String studentRegNo) {
        Optional<Student> studentOpt = studentService.findStudentByRegNo(studentRegNo);
        if (studentOpt.isEmpty()) {
            return "Transcript Generation Failed: Student not found.";
        }
        Student student = studentOpt.get();

        // StringBuilder is efficient for building strings in loops
        StringBuilder transcript = new StringBuilder();
        transcript.append("========================================\n");
        transcript.append("      ACADEMIC TRANSCRIPT\n");
        transcript.append("========================================\n");
        // This call uses Polymorphism, calling the specific getDetails() from the Student class
        transcript.append(student.getDetails()).append("\n\n");
        transcript.append("--- Courses & Grades ---\n");

        Map<String, Grade> grades = enrollmentService.getGradesForStudent(studentRegNo);
        if (student.getEnrolledCourses().isEmpty()) {
            transcript.append("No courses enrolled.\n");
        } else {
            for (Course course : student.getEnrolledCourses()) {
                Grade grade = grades.get(course.getCode());
                String gradeInfo = (grade != null) ? grade.name() + " (" + grade.getGradePoints() + " pts)" : "In Progress";
                
                // This implicitly uses course.toString() when printing, though we format it more here.
                transcript.append(String.format("%s - %s (%d credits) | Grade: %s\n",
                        course.getCode(), course.getTitle(), course.getCredits(), gradeInfo));
            }
        }
        
        transcript.append("\n----------------------------------------\n");
        transcript.append(String.format("Cumulative GPA: %.2f\n", calculateGPA(studentRegNo)));
        transcript.append("========================================\n");

        return transcript.toString();
    }
}