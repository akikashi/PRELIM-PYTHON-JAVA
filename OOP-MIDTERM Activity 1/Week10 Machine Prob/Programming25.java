import java.util.Scanner;

public class Programming25 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-28s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String contact = s("Contact Number: ");
        String flower = s("Flower Type: ");
        String arr = s("Arrangement Type (Bouquet/Vase/Box): ");
        double price = d("Price per Arrangement: ");
        int qty = (int) d("Quantity: ");
        String resDate = s("Reservation Date (YYYY-MM-DD): ");
        String delDate = s("Pickup/Delivery Date (YYYY-MM-DD): ");
        double delivery = d("Delivery Fee: ");
        double custom = d("Customization Fee: ");
        double other = d("Other Charges: ");
        double pct = d("Discount (%): ");
        double down = d("Down Payment: ");

        double resCost = price * qty;
        double addl = delivery + custom + other;
        double subtotal = resCost + addl;
        double discAmt = subtotal * (pct / 100);
        double total = subtotal - discAmt;
        double balance = total - down;

        String bar = "=".repeat(50), dash = "-".repeat(50);
        System.out.println();
        System.out.println(bar);
        System.out.println("    ******** FLOWER RESERVATION RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n  %-16s: %s%n", "Name", name, "Customer ID", id, "Contact Number", contact);
        System.out.println(dash);
        System.out.println("Reservation Summary");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n", "Flower Type", flower, "Arrangement", arr);
        System.out.printf("  %-28s %14d%n", "Quantity", qty);
        row("Price per Arrangement", price); row("Reservation Cost", resCost);
        System.out.printf("  %-16s: %s%n  %-16s: %s%n", "Reservation Date", resDate, "Pickup/Delivery", delDate);
        System.out.println(dash);
        System.out.println("Charges Breakdown");
        row("Delivery Fee", delivery); row("Customization Fee", custom); row("Other Charges", other); row("Subtotal", subtotal);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-28s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Bill", total);
        row("Down Payment", down); row("Remaining Balance", balance);
        System.out.println(bar);
    }
}
