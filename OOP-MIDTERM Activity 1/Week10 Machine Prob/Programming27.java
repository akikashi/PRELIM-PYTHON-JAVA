import java.util.Scanner;

public class Programming27 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }

    // Converts "HH:MM" to minutes after midnight
    static int toMinutes(String t) {
        String[] p = t.split(":");
        return Integer.parseInt(p[0].trim()) * 60 + Integer.parseInt(p[1].trim());
    }

    public static void main(String[] args) {
        String name = s("Customer Name: ");
        String id = s("Customer ID: ");
        String contact = s("Contact Number: ");
        String vType = s("Vehicle Type (Car/Motorcycle): ");
        String plate = s("Plate Number: ");
        String entry = s("Entry Time (HH:MM): ");
        String exit = s("Exit Time (HH:MM): ");
        double rate = d("Hourly Rate: ");
        double resFee = d("Reservation Fee: ");
        double overnight = d("Overnight Fee (0 if none): ");
        double penalty = d("Penalty Fee (0 if none): ");
        double pct = d("Discount (%): ");
        double cash = d("Cash Payment: ");

        int mins = toMinutes(exit) - toMinutes(entry);
        if (mins < 0) mins += 24 * 60;          // exit past midnight
        double hours = mins / 60.0;
        double parkFee = hours * rate;
        double subtotal = parkFee + resFee + overnight + penalty;
        double discAmt = subtotal * (pct / 100);
        double total = subtotal - discAmt;

        String bar = "=".repeat(46), dash = "-".repeat(46);
        System.out.println();
        System.out.println(bar);
        System.out.println("         ******** PARKING RECEIPT ********");
        System.out.println(bar);
        System.out.println("Customer Details");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n  %-16s: %s%n", "Name", name, "Customer ID", id, "Contact Number", contact);
        System.out.println(dash);
        System.out.println("Vehicle Details");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n", "Vehicle Type", vType, "Plate Number", plate);
        System.out.println(dash);
        System.out.println("Parking Summary");
        System.out.printf("  %-16s: %s%n  %-16s: %s%n", "Entry Time", entry, "Exit Time", exit);
        System.out.printf("  %-26s %14.2f%n", "Total Hours", hours);
        row("Hourly Rate", rate); row("Parking Fee", parkFee);
        System.out.println(dash);
        System.out.println("Charges Breakdown");
        row("Reservation Fee", resFee); row("Overnight Fee", overnight); row("Penalty Fee", penalty); row("Subtotal", subtotal);
        System.out.println(dash);
        System.out.println("Payment Summary");
        System.out.printf("  %-26s %13.2f%%%n", "Discount (%)", pct);
        row("Discount Amount", discAmt); row("Total Bill", total); row("Cash Payment", cash);
        if (cash >= total) row("Change", cash - total);
        else row("Remaining Balance", total - cash);
        System.out.println(bar);
    }
}
