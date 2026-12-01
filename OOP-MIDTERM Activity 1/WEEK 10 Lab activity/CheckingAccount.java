/** INHERITANCE: same reuse as SavingsAccount, but with a flat P10 withdrawal fee. */
public class CheckingAccount extends Account {
    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public double calculateWithdrawalFee() { return 10; }

    @Override
    public String getAccountType() { return "Checking"; }
}
