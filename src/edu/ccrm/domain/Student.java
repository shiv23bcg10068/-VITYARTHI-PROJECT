// File Location: src/edu/ccrm/domain/Student.java (UPDATED)
package edu.ccrm.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Student, inheriting common properties from the Person class.
 * This demonstrates Inheritance.
 */
public class Student extends Person {
    private String regNo;
    private String status;
    // UPDATED: Now this is a list of Course objects
    private List<Course> enrolledCourses;

    public Student(String regNo, String fullName, String email) {
        super(fullName, email);
        this.regNo = regNo;
        this.status = "Active";
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters for student-specific fields
    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // UPDATED: This method now returns a List of Courses
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    // A new method to add a course to the student's list
    public void enrollInCourse(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }
    
    @Override
    public String getDetails() {
        return String.format("Student [Reg No: %s, Name: %s, Status: %s]",
                regNo, fullName, status);
    }

    @Override
    public String toString() {
        return getDetails();
    }
}