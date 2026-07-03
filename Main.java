import payment.*;

/**
 * Q2: Main Demo — Exceptions, Finally, and Resource Handling
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  QUESTION 2: Exceptions, Finally & Resource Handling       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");

        // ============================================
        // Q2(a): Return value analysis
        // ============================================
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("Q2(a): RETURN VALUE ANALYSIS");
        System.out.println("═══════════════════════════════════════════════════════════════");
        ReturnValueDemo.main(args);

        // ============================================
        // Q2(b): risky() method
        // ============================================
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("Q2(b): risky() METHOD ANALYSIS");
        System.out.println("═══════════════════════════════════════════════════════════════");
        RiskyMethodDemo.main(args);

        // ============================================
        // Q2(c): Custom checked exception
        // ============================================
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("Q2(c): CUSTOM CHECKED EXCEPTION — InsufficientFundsException");
        System.out.println("═══════════════════════════════════════════════════════════════");

        PaymentAccount account = new PaymentAccount("PAY-001", 50000.0);

        // Test 1: Successful withdrawal
        System.out.println("\n--- Test 1: Successful Withdrawal ---");
        try {
            account.withdraw(20000.0);  // Should succeed
        } catch (InsufficientFundsException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // Test 2: Failed withdrawal (checked exception thrown)
        System.out.println("\n--- Test 2: Insufficient Funds (Exception Thrown) ---");
        try {
            account.withdraw(100000.0);  // Should fail — balance is 30,000
        } catch (InsufficientFundsException e) {
            System.out.println("✗ CAUGHT CHECKED EXCEPTION:");
            System.out.println("  " + e.toString());
            System.out.println("  Requested: UGX " + e.getRequestedAmount());
            System.out.println("  Available: UGX " + e.getAvailableBalance());
            System.out.println("  Account: " + e.getAccountNumber());
        }

        // Explain checked vs unchecked
        System.out.println("\n--- CHECKED vs UNCHECKED EXCEPTIONS ---");
        System.out.println("CHECKED (extends Exception):");
        System.out.println("  • Compiler FORCES handling (try-catch or throws)");
        System.out.println("  • Used for recoverable conditions");
        System.out.println("  • Example: InsufficientFundsException, IOException, SQLException");
        System.out.println();
        System.out.println("UNCHECKED (extends RuntimeException):");
        System.out.println("  • Compiler does NOT force handling");
        System.out.println("  • Used for programming errors");
        System.out.println("  • Example: NullPointerException, ArrayIndexOutOfBoundsException, IllegalArgumentException");

        // ============================================
        // Q2(d): Try-with-resources
        // ============================================
        System.out.println("\n═══════════════════════════════════════════════════════════════");
        System.out.println("Q2(d): TRY-WITH-RESOURCES (Fixes File Handle Leak)");
        System.out.println("═══════════════════════════════════════════════════════════════");

        String testFile = "test_input.txt";
        String copyFile = "test_output.txt";

        try {
            // Create test file
            FileHandler.createTestFile(testFile);
            System.out.println("Created test file: " + testFile);

            // Demonstrate the good way
            FileHandler.newGoodWay(testFile);

            // Demonstrate multiple resources
            FileHandler.copyFile(testFile, copyFile);
            FileHandler.newGoodWay(copyFile);

            // Cleanup
            new java.io.File(testFile).delete();
            new java.io.File(copyFile).delete();
            System.out.println("\nCleaned up test files.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  DEMO COMPLETE                                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
