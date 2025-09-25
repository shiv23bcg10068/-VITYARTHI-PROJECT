// File Location: src/edu/ccrm/domain/Grade.java
package edu.ccrm.domain;

/**
 * Represents the possible letter grades and their corresponding grade points.
 * This demonstrates an enum with a constructor, fields, and methods. [cite: 74]
 */
public enum Grade {
    S(10),
    A(9),
    B(8),
    C(7),
    D(6),
    E(5),
    F(0);

    private final int gradePoints;

    // Constructor for the enum
    private Grade(int points) {
        this.gradePoints = points;
    }

    // Getter for the grade points
    public int getGradePoints() {
        return this.gradePoints;
    }
}