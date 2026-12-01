import java.util.Scanner;

public class BankingApp {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to the OOP Banking System");
        double opening = readNonNegativeBalance();

        SavingsAccount savingsAccount = new SavingsAccount("SAV-1001", opening);
        CheckingAccount checkingAccount = new CheckingAccount("CHK-2001", opening);
        Account selectedAccount = savingsAccount;   // POLYMORPHISM: Account reference

        printAccountSummary(selectedAccount);
        boolean running = true;
        while (running) {
            showMenu();
            String choice = readLine("Choice: ");
            switch (choice) {
                case "1": {
                    double amt = readPositiveAmount("Amount to withdraw: ");
                    if (amt < 0) break;                       // invalid input already reported
                    double fee = selectedAccount.calculateWithdrawalFee();   // Savings 0 / Checking 10
                    if (selectedAccount.withdraw(amt)) {
                        System.out.printf("Withdrawal fee: ₱%.2f | New %s balance: ₱%.2f%n",
                                fee, selectedAccount.getAccountType(), selectedAccount.getBalance());
                    } else {
                        System.out.printf("Insufficient funds: %.2f + fee %.2f exceeds balance ₱%.2f. No fee charged.%n",
                                amt, fee, selectedAccount.getBalance());
                    }
                    break;
                }
                case "2": {
                    double amt = readPositiveAmount("Amount to deposit: ");
                    if (amt < 0) break;
                    if (selectedAccount.deposit(amt)) {
                        System.out.printf("New %s balance: ₱%.2f%n",
                                selectedAccount.getAccountType(), selectedAccount.getBalance());
                    }
                    break;
                }
                case "3":
                    printAccountSummary(selectedAccount);
                    break;
                case "4":
                    // Switching only changes the reference; neither balance is reset
                    selectedAccount = (selectedAccount == savingsAccount) ? checkingAccount : savingsAccount;
                    printAccountSummary(selectedAccount);
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
            }
        }
        System.out.println("Thank you for using the system!");
    }

    static void showMenu() {
        System.out.println("1 Withdraw  2 Deposit  3 Show balance  4 Switch account  5 Exit");
    }

    static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /** Repeats until the user enters a number >= 0. */
    static double readNonNegativeBalance() {
        while (true) {
            String in = readLine("Opening balance: ");
            try {
                double v = Double.parseDouble(in);
                if (v >= 0) return v;
                System.out.println("Opening balance cannot be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    /** Returns a positive amount, or -1 after printing a message if the input is invalid. */
    static double readPositiveAmount(String prompt) {
        String in = readLine(prompt);
        try {
            double v = Double.parseDouble(in);
            if (v > 0) return v;
            System.out.println("Amount must be greater than zero. Balance unchanged.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Balance unchanged.");
        }
        return -1;
    }

    static void printAccountSummary(Account account) {
        System.out.printf("Current account: %s | Balance: ₱%.2f%n",
                account.getAccountType(), account.getBalance());
    }
}
