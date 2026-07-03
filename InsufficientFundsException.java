package payment;

/**
 * Q2(c): Custom CHECKED Exception for payment system.
 * 
 * CHECKED vs UNCHECKED:
 * - CHECKED: Extends Exception. Compiler forces you to handle it (try-catch or throws).
 *   Used for recoverable conditions (e.g., insufficient funds, file not found).
 * 
 * - UNCHECKED: Extends RuntimeException. Compiler does NOT force handling.
 *   Used for programming errors (e.g., NullPointerException, ArrayIndexOutOfBounds).
 * 
 * This is CHECKED because insufficient funds is a business condition
 * that the caller should explicitly handle.
 */
public class InsufficientFundsException extends Exception {

    private double requestedAmount;
    private double availableBalance;
    private String accountNumber;

    /**
     * Constructor with detailed information
     */
    public InsufficientFundsException(String message, double requestedAmount, 
                                       double availableBalance, String accountNumber) {
        super(message);
        this.requestedAmount = requestedAmount;
        this.availableBalance = availableBalance;
        this.accountNumber = accountNumber;
    }

    /**
     * Constructor with just message
     */
    public InsufficientFundsException(String message) {
        super(message);
    }

    // Getters for exception details
    public double getRequestedAmount() { return requestedAmount; }
    public double getAvailableBalance() { return availableBalance; }
    public String getAccountNumber() { return accountNumber; }

    @Override
    public String toString() {
        return "InsufficientFundsException[" +
               "message=" + getMessage() + ", " +
               "requested=UGX " + requestedAmount + ", " +
               "available=UGX " + availableBalance + ", " +
               "account=" + accountNumber + "]";
    }
}
