/** INHERITANCE: reuses Account's number, balance, deposit and withdraw. */
public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public double calculateWithdrawalFee() { return 0; }

    @Override
    public String getAccountType() { return "Savings"; }
}
