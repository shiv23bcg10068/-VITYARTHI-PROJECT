// File Location: src/edu/ccrm/service/CourseService.java
package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages all business logic related to Courses.
 */
public class CourseService {

    private final List<Course> courses = new ArrayList<>();

    public CourseService() {
        // Initialize with some sample data for testing
        initializeSampleCourses();
    }

    /**
     * Adds a new course to the system.
     * @param course The course to add.
     * @return true if added successfully, false if a course with the same code already exists.
     */
    public boolean addCourse(Course course) {
        if (findCourseByCode(course.getCode()).isPresent()) {
            return false; // Course with this code already exists
        }
        courses.add(course);
        return true;
    }

    /**
     * Finds a course by its unique code.
     * @param code The course code (e.g., "CS101").
     * @return An Optional containing the Course if found, otherwise an empty Optional.
     */
    public Optional<Course> findCourseByCode(String code) {
        for (Course course : courses) {
            if (course.getCode().equalsIgnoreCase(code)) {
                return Optional.of(course);
            }
        }
        return Optional.empty();
    }

    /**
     * Retrieves all courses in the system.
     * @return A list of all courses.
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses); // Return a copy to prevent external modification
    }

    // --- Private helper to create dummy data ---
    private void initializeSampleCourses() {
        Course javaCourse = new Course.CourseBuilder("CS101", "Introduction to Java")
                .withCredits(3)
                .withDepartment("Computer Science")
                .withSemester(Semester.FALL)
                .build();

        Course pythonCourse = new Course.CourseBuilder("CS102", "Python Programming")
                .withCredits(3)
                .withDepartment("Computer Science")
                .withSemester(Semester.FALL)
                .build();
        
        Course dbCourse = new Course.CourseBuilder("IT201", "Database Systems")
                .withCredits(4)
                .withDepartment("Information Technology")
                .withSemester(Semester.SPRING)
                .build();

        courses.add(javaCourse);
        courses.add(pythonCourse);
        courses.add(dbCourse);
    }
}