import java.util.Scanner;

public class Programming20 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-28s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        int n;
        do { n = (int) d("Number of items (at least 3): "); } while (n < 3);
        String[] item = new String[n];
        int[] qty = new int[n];
        double[] price = new double[n], total = new double[n];
        double subtotal = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("Item " + (i + 1) + ":");
            item[i] = s("  Item Name: ");
            qty[i] = (int) d("  Quantity: ");
            price[i] = d("  Price per Item: ");
            total[i] = qty[i] * price[i];
            subtotal += total[i];
        }
        double pct = d("Discount (%): ");
        double tendered = d("Amount Tendered: ");
        double discAmt = subtotal * (pct / 100);
        double due = subtotal - discAmt;
        double change = tendered - due;

        String bar = "=".repeat(52), dash = "-".repeat(52);
        System.out.println();
        System.out.println(bar);
        System.out.println("          ******** CUSTOMER RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Name", name, "Customer ID", id);
        System.out.println(dash);
        System.out.println("Purchased Items");
        System.out.printf("  %-18s %5s %12s %12s%n", "Item Name", "Qty", "Price", "Total");
        for (int i = 0; i < n; i++)
            System.out.printf("  %-18s %5d %,12.2f %,12.2f%n", item[i], qty[i], price[i], total[i]);
        System.out.println(dash);
        System.out.println("Payment Summary");
        row("Subtotal", subtotal);
        System.out.printf("  %-28s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Amount Due", due);
        row("Amount Tendered", tendered); row("Change", change);
        System.out.println(bar);
    }
}
