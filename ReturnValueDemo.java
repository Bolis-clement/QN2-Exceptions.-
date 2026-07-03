package payment;

/**
 * Q2(a): Demonstrates exception handling with return values.
 * 
 * KEY CONCEPT: When an exception is thrown, the method exits immediately.
 * The 'finally' block ALWAYS executes, but if it contains a return statement,
 * that return value OVERRIDES any return/throw from try/catch.
 */
public class ReturnValueDemo {

    public static int tricky() {
        int x = 10;
        try {
            x = x + 5;        // x = 15
            return x;         // Returns 15? NOT YET — finally runs first!
        } catch (Exception e) {
            x = x + 10;       // Never reached
            return x;
        } finally {
            x = x + 20;       // x = 35 (but local variable, doesn't affect return)
            System.out.println("Finally: x = " + x);  // Prints 35
            // If finally had 'return x;' here, it would override the try's return!
        }
    }

    /**
     * More complex example — what the exam likely tests
     */
    public static int confusing() {
        int result = 0;
        try {
            result = 10;
            return result;    // Try to return 10
        } finally {
            result = 99;      // Changes local variable
            System.out.println("Finally sets result to " + result);
            // No return here, so try's return (10) wins
        }
    }

    /**
     * CRITICAL CASE: finally with return OVERRIDES everything
     */
    public static int overrideDemo() {
        try {
            System.out.println("Try block running...");
            return 100;       // This return is OVERRIDDEN by finally!
        } finally {
            System.out.println("Finally block running...");
            return 999;       // THIS return wins! Suppresses try's return!
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Q2(a): Return Value Analysis ===\n");

        System.out.println("Test 1: tricky()");
        System.out.println("Result: " + tricky());
        System.out.println("Explanation: try returns 15, finally runs but doesn't return.\n");

        System.out.println("Test 2: confusing()");
        System.out.println("Result: " + confusing());
        System.out.println("Explanation: finally changes local var but doesn't return. try's 10 wins.\n");

        System.out.println("Test 3: overrideDemo() — CRITICAL!");
        System.out.println("Result: " + overrideDemo());
        System.out.println("Explanation: finally's return OVERRIDES try's return! Returns 999, not 100!\n");
    }
}
