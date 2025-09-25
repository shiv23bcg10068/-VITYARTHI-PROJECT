// File Location: src/edu/ccrm/io/BackupService.java
package edu.ccrm.io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.stream.Stream;

/**
 * Handles backup operations and directory utilities.
 */
public class BackupService {

    /**
     * Creates a timestamped backup of files from a source directory.
     * @param sourceDir The directory containing files to back up (e.g., where exports are).
     * @param backupParentDir The parent directory where the new backup folder will be created.
     * @return The path to the newly created backup folder.
     * @throws IOException If an I/O error occurs.
     */
    public Path createBackup(Path sourceDir) throws IOException {
        // 1. Generate a timestamp for the folder name
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path backupDir = sourceDir.resolve("backups").resolve("backup_" + timestamp);

        // 2. Create the new backup directory
        Files.createDirectories(backupDir);

        // 3. Use Files.walk to find files to copy (e.g., our .csv exports)
        try (Stream<Path> stream = Files.walk(sourceDir, 1)) { // depth of 1 to only get files in the root
            stream.filter(Files::isRegularFile)
                .filter(p -> p.toString().endsWith(".csv"))
                .forEach(sourceFile -> {
                    try {
                        Path destFile = backupDir.resolve(sourceFile.getFileName());
                        Files.copy(sourceFile, destFile, StandardCopyOption.REPLACE_EXISTING);
                    } catch (IOException e) {
                        // In a real app, handle this more gracefully
                        e.printStackTrace();
                    }
                });
        }
        
        return backupDir;
    }

    /**
     * Recursively calculates the total size of a directory.
     * This method demonstrates recursion using the modern Files.walk API.
     * @param directory The path to the directory.
     * @return The total size in bytes.
     * @throws IOException If an I/O error occurs.
     */
    public long calculateDirectorySize(Path directory) throws IOException {
        try (Stream<Path> stream = Files.walk(directory)) {
            return stream
                .filter(Files::isRegularFile)
                .mapToLong(p -> {
                    try {
                        return Files.size(p);
                    } catch (IOException e) {
                        return 0L;
                    }
                })
                .sum();
        }
    }
}