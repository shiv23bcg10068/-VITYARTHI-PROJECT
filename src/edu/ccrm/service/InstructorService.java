// File Location: src/edu/ccrm/service/InstructorService.java
package edu.ccrm.service;

import edu.ccrm.domain.Instructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Manages all business logic related to Instructors.
 */
public class InstructorService {
    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorService() {
        initializeSampleInstructors();
    }

    public Optional<Instructor> findInstructorByName(String name) {
        return instructors.stream()
                .filter(inst -> inst.getFullName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Instructor> getAllInstructors() {
        return new ArrayList<>(instructors);
    }

    private void initializeSampleInstructors() {
        instructors.add(new Instructor("Dr. Alan Turing", "alan.t@ccrm.edu", "Computer Science", "Theory of Computation"));
        instructors.add(new Instructor("Dr. Grace Hopper", "grace.h@ccrm.edu", "Information Technology", "Compilers"));
    }
}