package com.yurii.pavlenko;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Modern file backup simulation using Path.of() available since Java 11.
 */
public class Solution {

    public static void main(String[] args) {
        // Using Path.of() is the modern way (Java 11+)
        Path sourcePath = Path.of("letters.bin");
        Path targetPath = Path.of("letters_copy.bin");

        try {
            byte[] buffer = Files.readAllBytes(sourcePath);
            Files.write(targetPath, buffer);

            System.out.println("Backup created successfully: letters_copy.bin using Path.of()");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}