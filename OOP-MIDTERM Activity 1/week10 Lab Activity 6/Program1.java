import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = "-".repeat(54);

        System.out.println("Welcome!");
        double balance = readAmount(sc, "Enter your balance: ", true);

        boolean running = true;
        while (running) {
            System.out.println(line);
            System.out.println("Select an option:");
            System.out.println("1. Withdraw Amount");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Exit");
            System.out.println(line);
            System.out.print("Option: ");
            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1": {
                    System.out.println("How much amount you want to withdraw from your account?");
                    double amt = readAmount(sc, "Amount: ", false);
                    if (amt > balance) {
                        System.out.println("Insufficient balance. Your balance is: " + fmt(balance));
                    } else {
                        balance -= amt;
                        System.out.println("Your new balance is: " + fmt(balance));
                    }
                    break;
                }
                case "2": {
                    System.out.println("How much amount you want to deposit in your account?");
                    double amt = readAmount(sc, "Amount: ", false);
                    balance += amt;
                    System.out.println("Your new balance is: " + fmt(balance));
                    break;
                }
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1, 2, or 3.");
            }
        }
        System.out.println("Thank you for using the system!");
    }

    // Repeats until a valid number is entered (zero allowed only for the opening balance)
    static double readAmount(Scanner sc, String prompt, boolean allowZero) {
        while (true) {
            System.out.print(prompt);
            try {
                double v = Double.parseDouble(sc.nextLine().trim());
                if (v > 0 || (allowZero && v == 0)) return v;
                System.out.println(allowZero ? "Balance cannot be negative." : "Amount must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Whole numbers print without decimals (1234), otherwise 2 decimals (101.50)
    static String fmt(double v) {
        return v == Math.floor(v) ? String.valueOf((long) v) : String.format("%.2f", v);
    }
}
