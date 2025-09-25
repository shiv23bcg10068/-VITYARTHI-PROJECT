// File Location: src/edu/ccrm/exception/MaxCreditLimitExceededException.java
package edu.ccrm.exception;

/**
 * A checked exception thrown when an enrollment would cause a student to
 * exceed the maximum allowed credits for a semester.
 */
public class MaxCreditLimitExceededException extends Exception {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}