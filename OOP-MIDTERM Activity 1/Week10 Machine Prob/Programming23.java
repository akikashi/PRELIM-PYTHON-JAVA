import java.util.Scanner;

public class Programming23 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String license = s("Driver's License Number: ");
        String vType = s("Vehicle Type (Sedan/SUV/Van): ");
        String model = s("Vehicle Model: ");
        double rate = d("Rental Rate per Day: ");
        int days = (int) d("Number of Rental Days: ");
        String pickup = s("Pickup Date (YYYY-MM-DD): ");
        String ret = s("Return Date (YYYY-MM-DD): ");
        double ins = d("Insurance Fee: ");
        double fuel = d("Fuel Charge: ");
        double other = d("Other Charges: ");
        double pct = d("Discount (%): ");
        double paid = d("Amount Paid: ");

        double rentCost = rate * days;
        double addl = ins + fuel + other;
        double subtotal = rentCost + addl;
        double discAmt = subtotal * (pct / 100);
        double due = subtotal - discAmt;

        String bar = "=".repeat(46), dash = "-".repeat(46);
        System.out.println();
        System.out.println(bar);
        System.out.println("      ******** CAR RENTAL RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n  %-14s: %s%n", "Name", name, "Customer ID", id, "License No.", license);
        System.out.println(dash);
        System.out.println("Vehicle Information");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Vehicle Type", vType, "Vehicle Model", model);
        row("Rate per Day", rate);
        System.out.println(dash);
        System.out.println("Rental Summary");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Pickup Date", pickup, "Return Date", ret);
        System.out.printf("  %-26s %14d%n", "Number of Days", days);
        row("Rental Cost", rentCost);
        System.out.println(dash);
        System.out.println("Charges Breakdown");
        row("Insurance Fee", ins); row("Fuel Charge", fuel); row("Other Charges", other); row("Subtotal", subtotal);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-26s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Amount Due", due); row("Amount Paid", paid);
        if (paid >= due) row("Change", paid - due);
        else row("Remaining Balance", due - paid);
        System.out.println(bar);
    }
}
