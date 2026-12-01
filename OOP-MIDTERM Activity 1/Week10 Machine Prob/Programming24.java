import java.util.Scanner;

public class Programming24 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-28s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String type;
        do { type = s("Order Type (Dine-In/Takeout): "); }
        while (!type.equalsIgnoreCase("Dine-In") && !type.equalsIgnoreCase("Takeout"));
        boolean dineIn = type.equalsIgnoreCase("Dine-In");
        type = dineIn ? "Dine-In" : "Takeout";

        int n;
        do { n = (int) d("Number of menu items (at least 3): "); } while (n < 3);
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
        double service = d("Service Charge (0 if Takeout): ");
        double packaging = d("Packaging Fee (0 if Dine-In): ");
        double pct = d("Discount (%): ");
        double tendered = d("Amount Tendered: ");

        double charge = dineIn ? service : packaging;
        double before = subtotal + charge;
        double discAmt = before * (pct / 100);
        double due = before - discAmt;
        double change = tendered - due;

        String bar = "=".repeat(52), dash = "-".repeat(52);
        System.out.println();
        System.out.println(bar);
        System.out.println("        ******** RESTAURANT RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n", "Name", name, "Order Type", type);
        System.out.println(dash);
        System.out.println("Order Summary");
        System.out.printf("  %-18s %5s %12s %12s%n", "Item Name", "Qty", "Price", "Total");
        for (int i = 0; i < n; i++)
            System.out.printf("  %-18s %5d %,12.2f %,12.2f%n", item[i], qty[i], price[i], total[i]);
        System.out.println(dash);
        System.out.println("Billing Summary");
        row("Subtotal", subtotal);
        row(dineIn ? "Service Charge" : "Packaging Fee", charge);
        row("Total Before Discount", before);
        System.out.printf("  %-28s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Amount Due", due);
        row("Amount Tendered", tendered); row("Change", change);
        System.out.println(bar);
    }
}
