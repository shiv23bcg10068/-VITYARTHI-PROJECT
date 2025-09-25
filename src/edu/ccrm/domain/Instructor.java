// File Location: src/edu/ccrm/domain/Instructor.java
package edu.ccrm.domain;

/**
 * Represents an Instructor, also inheriting from Person.
 */
public class Instructor extends Person {
    private String department;
    private String specialization;

    public Instructor(String fullName, String email, String department, String specialization) {
        super(fullName, email);
        this.department = department;
        this.specialization = specialization;
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String getDetails() {
        return String.format("Instructor [Name: %s, Department: %s, Specialization: %s]",
                fullName, department, specialization);
    }

    @Override
    public String toString() {
        return getDetails();
    }
}