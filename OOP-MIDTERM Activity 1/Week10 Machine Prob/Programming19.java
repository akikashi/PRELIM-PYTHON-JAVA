import java.util.Scanner;

public class Programming19 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-26s %,14.2f%n", l, v); }
    static void line(char c) { System.out.println(String.valueOf(c).repeat(46)); }

    public static void main(String[] args) {
        String name = s("Student Name: ");
        String id = s("Student ID: ");
        String course = s("Course/Program: ");
        String year = s("Year Level: ");
        int units = (int) d("Number of Units Enrolled: ");
        double perUnit = d("Tuition Fee per Unit: ");
        double misc = d("Miscellaneous Fee: ");
        double lab = d("Laboratory Fee: ");
        double lib = d("Library Fee: ");
        double other = d("Other Fees: ");
        double down = d("Down Payment: ");
        double disc = d("Scholarship Discount: ");

        double tuition = units * perUnit;
        double addl = lab + lib + other;
        double gross = tuition + misc + addl;
        double net = gross - disc;
        double balance = net - down;

        System.out.println();
        line('=');
        System.out.println("    *** STUDENT TUITION BILLING SYSTEM ***");
        line('=');
        System.out.println("Student Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n  %-14s: %s%n  %-14s: %s%n", "Name", name, "Student ID", id, "Course", course, "Year Level", year);
        line('-');
        System.out.println("Enrollment Summary");
        System.out.printf("  %-26s %,14d%n", "Units Enrolled", units);
        row("Tuition per Unit", perUnit); row("Tuition Fee Total", tuition);
        line('-');
        System.out.println("Fees Breakdown");
        row("Miscellaneous Fee", misc); row("Laboratory Fee", lab); row("Library Fee", lib);
        row("Other Fees", other); row("Gross Total Fee", gross);
        line('-');
        System.out.println("Payment Summary");
        row("Scholarship Discount", disc); row("Net Total Fee", net);
        row("Down Payment", down); row("Remaining Balance", balance);
        line('=');
    }
}
