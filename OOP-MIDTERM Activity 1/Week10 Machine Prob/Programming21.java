import java.util.Scanner;

public class Programming21 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String event = s("Event Name: ");
        String type = s("Ticket Type (Regular/VIP): ");
        double price = d("Ticket Price: ");
        int qty = (int) d("Number of Tickets: ");
        double pct = d("Discount (%): ");
        double tendered = d("Amount Tendered: ");

        double totalCost = price * qty;
        double discAmt = totalCost * (pct / 100);
        double due = totalCost - discAmt;
        double change = tendered - due;

        String bar = "=".repeat(46), dash = "-".repeat(46);
        System.out.println();
        System.out.println(bar);
        System.out.println("          ******** EVENT TICKET ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Name", name, "Customer ID", id);
        System.out.println(dash);
        System.out.println("Ticket Information");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Event Name", event, "Ticket Type", type);
        row("Ticket Price", price);
        System.out.printf("  %-26s %14d%n", "Number of Tickets", qty);
        row("Total Ticket Cost", totalCost);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-26s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Final Amount Due", due);
        row("Amount Tendered", tendered); row("Change", change);
        System.out.println(bar);
    }
}
