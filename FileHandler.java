package payment;

import java.io.*;

/**
 * Q2(d): File handling with try-with-resources.
 * 
 * PROBLEM (old way - leaks file handle):
 *   BufferedReader reader = new BufferedReader(new FileReader("file.txt"));
 *   String line = reader.readLine();  // If exception here, close() never called!
 *   reader.close();                   // Leaked handle!
 * 
 * SOLUTION (try-with-resources):
 *   AutoCloseable resources are automatically closed, even if exception occurs.
 *   The resource is declared in try( ... ) and closed after try block exits.
 */
public class FileHandler {

    /**
     * OLD WAY: Leaks file handle if exception occurs before close()
     */
    public static void oldBadWay(String filename) throws IOException {
        System.out.println("--- OLD BAD WAY (leaks handle) ---");
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line = reader.readLine();  // Exception here? → close() never called!
        System.out.println("First line: " + line);
        reader.close();                   // Might never reach here!
    }

    /**
     * NEW WAY: try-with-resources — ALWAYS closes the reader!
     * 
     * Syntax: try (ResourceType resource = new ResourceType()) { ... }
     * 
     * The resource MUST implement AutoCloseable (BufferedReader does).
     * Close() is called automatically at the end of the try block,
     * even if an exception is thrown!
     */
    public static void newGoodWay(String filename) {
        System.out.println("\n--- NEW GOOD WAY (try-with-resources) ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            // reader is automatically closed after this block, GUARANTEED!
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("Read: " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        // reader.close() called automatically here — no leak!
    }

    /**
     * Multiple resources in try-with-resources
     */
    public static void copyFile(String source, String dest) {
        System.out.println("\n--- Multiple Resources (copy file) ---");

        try (BufferedReader reader = new BufferedReader(new FileReader(source));
             BufferedWriter writer = new BufferedWriter(new FileWriter(dest))) {

            // Both reader AND writer will be closed automatically!
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("File copied successfully!");

        } catch (IOException e) {
            System.out.println("Copy failed: " + e.getMessage());
        }
        // Both resources closed in REVERSE order of creation (writer first, then reader)
    }

    /**
     * Create a test file for demonstration
     */
    public static void createTestFile(String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("Line 1: Hello from the test file!");
            writer.newLine();
            writer.write("Line 2: This demonstrates try-with-resources.");
            writer.newLine();
            writer.write("Line 3: The file handle is always closed properly.");
        }
    }
}
