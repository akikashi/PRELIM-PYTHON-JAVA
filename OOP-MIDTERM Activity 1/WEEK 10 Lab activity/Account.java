/** ABSTRACTION: abstract base class. All balance arithmetic lives here. */
public abstract class Account {
    // ENCAPSULATION: private fields, read-only getters
    private final String accountNumber;
    private double balance;

    public Account(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    /** Adds amount to balance. Returns false (no change) if amount <= 0. */
    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    /**
     * Withdraws amount plus fee. Returns false (no change, no fee) if amount <= 0
     * or if amount + fee exceeds the balance.
     * POLYMORPHISM: calculateWithdrawalFee() runs the subclass version of the current object.
     */
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        double fee = calculateWithdrawalFee();
        if (amount + fee > balance) return false;
        balance -= (amount + fee);
        return true;
    }

    // Abstract: each account type decides its own fee and name
    public abstract double calculateWithdrawalFee();
    public abstract String getAccountType();
}
