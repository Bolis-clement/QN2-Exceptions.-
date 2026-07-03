package payment;

/**
 * Q2(b): risky() method with different exception scenarios.
 * 
 * risky(0): No exception thrown. Returns normally.
 * risky(2): Exception thrown, caught, and rethrown or handled.
 */
public class RiskyMethodDemo {

    public static int risky(int choice) {
        try {
            System.out.println("Try starts");
            if (choice == 0) {
                System.out.println("No exception (choice=0)");
                return 10;           // Normal return
            } else if (choice == 1) {
                throw new RuntimeException("Choice 1 exception");
            } else if (choice == 2) {
                throw new Exception("Choice 2 checked exception");
            }
            return 0;
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
            return 20;               // Return from catch
        } catch (Exception e) {
            System.out.println("Caught Exception: " + e.getMessage());
            return 30;               // Return from catch
        } finally {
            System.out.println("Finally always runs");
            // If this had 'return 99;', it would override all above returns!
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Q2(b): risky() Method Analysis ===\n");

        System.out.println("--- risky(0) ---");
        int result0 = risky(0);
        System.out.println("Returned: " + result0);
        System.out.println("Analysis: No exception. try returns 10. finally runs. Result = 10\n");

        System.out.println("--- risky(2) ---");
        int result2 = risky(2);
        System.out.println("Returned: " + result2);
        System.out.println("Analysis: Exception thrown. Caught by catch(Exception). Returns 30. finally runs. Result = 30\n");
    }
}
