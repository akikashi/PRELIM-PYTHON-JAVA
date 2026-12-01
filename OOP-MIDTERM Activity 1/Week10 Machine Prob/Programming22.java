import java.util.Scanner;

public class Programming22 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String type = s("Reservation Type (Room/Cottage/Table): ");
        double duration = d("Number of Days/Hours Reserved: ");
        double rate = d("Rate per Day/Hour: ");
        double food = d("Food Charges: ");
        double service = d("Service Charges: ");
        double other = d("Other Charges: ");
        double pct = d("Discount (%): ");
        double down = d("Down Payment: ");

        double resCost = duration * rate;
        double addl = food + service + other;
        double subtotal = resCost + addl;
        double discAmt = subtotal * (pct / 100);
        double total = subtotal - discAmt;
        double balance = total - down;

        String bar = "=".repeat(46), dash = "-".repeat(46);
        System.out.println();
        System.out.println(bar);
        System.out.println("      ******** RESERVATION BILLING ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Name", name, "Customer ID", id);
        System.out.println(dash);
        System.out.println("Reservation Details");
        System.out.printf("  %-14s: %s%n", "Type", type);
        System.out.printf("  %-26s %14.2f%n", "Duration (Days/Hours)", duration);
        row("Rate", rate); row("Reservation Cost", resCost);
        System.out.println(dash);
        System.out.println("Charges Breakdown");
        row("Food Charges", food); row("Service Charges", service); row("Other Charges", other); row("Subtotal", subtotal);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-26s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Bill", total);
        row("Down Payment", down); row("Remaining Balance", balance);
        System.out.println(bar);
    }
}
