// File Location: src/edu/ccrm/io/ImportExportService.java
package edu.ccrm.io;

import edu.ccrm.domain.Student;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Handles importing and exporting data to and from CSV-like text files using NIO.2.
 */
public class ImportExportService {

    /**
     * Exports a list of students to a specified file.
     * @param students The list of students to export.
     * @param filePath The path to the output file.
     * @throws IOException If an I/O error occurs.
     */
    public void exportStudents(List<Student> students, Path filePath) throws IOException {
        List<String> lines = students.stream()
                .map(s -> String.join(",", s.getRegNo(), s.getFullName(), s.getEmail()))
                .collect(Collectors.toList());
        
        Files.write(filePath, lines);
    }

    /**
     * Imports students from a specified file.
     * @param filePath The path to the input file.
     * @return A list of students imported from the file.
     * @throws IOException If an I/O error occurs.
     */
    public List<Student> importStudents(Path filePath) throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines
                .map(line -> {
                    String[] parts = line.split(",");
                    if (parts.length == 3) {
                        return new Student(parts[0].trim(), parts[1].trim(), parts[2].trim());
                    }
                    return null;
                })
                .filter(s -> s != null) // Filter out any malformed lines
                .collect(Collectors.toList());
        }
    }
}