// File Location: src/edu/ccrm/exception/DuplicateEnrollmentException.java
package edu.ccrm.exception;

/**
 * A checked exception thrown when an attempt is made to enroll a student
 * in a course they are already enrolled in.
 */
public class DuplicateEnrollmentException extends Exception {
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}