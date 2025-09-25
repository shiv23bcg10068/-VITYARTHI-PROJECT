// File Location: src/edu/ccrm/domain/Course.java
package edu.ccrm.domain;

/**
 * Represents a Course in the institution.
 * This class uses the Builder design pattern for object creation.
 */
public class Course {
    private final String code; // e.g., CS101
    private final String title;
    private int credits;
    private Instructor instructor;
    private final Semester semester;
    private final String department;

    // Private constructor that takes a builder as an argument
    private Course(CourseBuilder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.instructor = builder.instructor;
        this.semester = builder.semester;
        this.department = builder.department;
    }

    // --- Getters for all fields ---
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredits() { return credits; }
    public Instructor getInstructor() { return instructor; }
    public Semester getSemester() { return semester; }
    public String getDepartment() { return department; }

    // --- We only allow setting an instructor after creation ---
    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    @Override
    public String toString() {
        String instructorName = (instructor != null) ? instructor.getFullName() : "Not Assigned";
        return String.format("Course[Code: %s, Title: %s, Credits: %d, Department: %s, Instructor: %s]",
                code, title, credits, department, instructorName);
    }

    // --- The static nested Builder class --- 
    public static class CourseBuilder {
        private final String code;
        private final String title;
        private int credits;
        private Instructor instructor;
        private Semester semester;
        private String department;

        // Builder constructor with mandatory fields
        public CourseBuilder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        // --- Methods to set optional parameters, returning the builder for chaining ---
        public CourseBuilder withCredits(int credits) {
            this.credits = credits;
            return this;
        }

        public CourseBuilder withInstructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public CourseBuilder withSemester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public CourseBuilder withDepartment(String department) {
            this.department = department;
            return this;
        }

        // The final build method that creates the Course object
        public Course build() {
            // Here you could add validation if needed (e.g., credits > 0)
            return new Course(this);
        }
    }
}