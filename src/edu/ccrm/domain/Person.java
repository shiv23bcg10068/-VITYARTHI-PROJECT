// File Location: src/edu/ccrm/domain/Person.java
package edu.ccrm.domain;

import java.time.LocalDate;

/**
 * An abstract base class representing a person.
 * Demonstrates Abstraction and serves as a base for Inheritance. [cite: 60, 61]
 */
public abstract class Person {
    protected String fullName;
    protected String email;
    protected final LocalDate creationDate; // Using the Date/Time API [cite: 18]

    public Person(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
        this.creationDate = LocalDate.now();
    }

    // Getters and Setters demonstrate Encapsulation [cite: 59]
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    // An abstract method that subclasses MUST implement
    public abstract String getDetails();

    @Override
    public String toString() {
        return "Name: " + fullName + ", Email: " + email;
    }
}