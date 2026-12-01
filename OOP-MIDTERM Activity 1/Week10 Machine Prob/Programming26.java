import java.util.Scanner;

public class Programming26 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String contact = s("Contact Number: ");
        String product = s("Product Name: ");
        String brand = s("Brand: ");
        double price = d("Price per Pack: ");
        int qty = (int) d("Quantity: ");
        double pack = d("Packaging Fee: ");
        double delivery = d("Delivery Fee (0 if none): ");
        double pct = d("Discount (%): ");
        double cash = d("Cash Payment: ");

        double prodCost = price * qty;
        double subtotal = prodCost + pack + delivery;
        double discAmt = subtotal * (pct / 100);
        double total = subtotal - discAmt;

        String bar = "=".repeat(48), dash = "-".repeat(48);
        System.out.println();
        System.out.println(bar);
        System.out.println("      ******** KMART PURCHASE RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n  %-16s: %s%n", "Name", name, "Customer ID", id, "Contact Number", contact);
        System.out.println(dash);
        System.out.println("Order Summary");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n", "Product Name", product, "Brand", brand);
        row("Price per Pack", price);
        System.out.printf("  %-26s %14d%n", "Quantity", qty);
        row("Total Product Cost", prodCost);
        System.out.println(dash);
        System.out.println("Charges");
        row("Packaging Fee", pack); row("Delivery Fee", delivery); row("Subtotal", subtotal);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-26s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Bill", total); row("Cash Payment", cash);
        if (cash >= total) row("Change", cash - total);
        else row("Remaining Balance", total - cash);
        System.out.println(bar);
    }
}
