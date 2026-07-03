package payment;

/**
 * Q2(c): PaymentAccount with withdraw() that throws InsufficientFundsException.
 * 
 * Because InsufficientFundsException is CHECKED, the method MUST declare it
 * with 'throws' — the compiler will enforce this.
 */
public class PaymentAccount {

    private String accountNumber;
    private double balance;

    public PaymentAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    /**
     * Withdraws amount from account.
     * Declares InsufficientFundsException (CHECKED) in signature.
     * Callers MUST handle this exception!
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            // Throw the CHECKED exception — caller must handle it
            throw new InsufficientFundsException(
                "Withdrawal of UGX " + amount + " exceeds available balance of UGX " + balance,
                amount,
                balance,
                accountNumber
            );
        }

        balance -= amount;
        System.out.println("✓ Withdrew UGX " + amount + " from " + accountNumber);
        System.out.println("  New balance: UGX " + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✓ Deposited UGX " + amount + " to " + accountNumber);
        }
    }

    public double getBalance() { return balance; }
    public String getAccountNumber() { return accountNumber; }
}
