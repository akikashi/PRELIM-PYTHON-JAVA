import java.util.Scanner;

public class Programming18 {
    static Scanner sc = new Scanner(System.in);
    static String s(String p) { System.out.print(p); return sc.nextLine().trim(); }
    static double d(String p) { return Double.parseDouble(s(p)); }
    static void row(String l, double v) { System.out.printf("  %-30s %,14.2f%n", l, v); }
    static void line() { System.out.println("=".repeat(48)); }

    public static void main(String[] args) {
        System.out.println("--- Employee Information ---");
        String name = s("Employee Name: ");
        String id = s("Employee ID: ");
        String dept = s("Department: ");
        double salary = d("Basic Monthly Salary: ");
        System.out.println("--- Payroll Information ---");
        String start = s("Payroll Start Date (YYYY-MM-DD): ");
        String end = s("Payroll End Date (YYYY-MM-DD): ");
        String payout = s("Payout Date (YYYY-MM-DD): ");
        System.out.println("--- Work Details ---");
        double reg = d("Total Regular Hours Worked: ");
        double ot = d("Overtime Hours Worked: ");
        double absent = d("Number of Absent Days: ");
        System.out.println("--- Allowances ---");
        double rice = d("Rice Allowance: ");
        double trans = d("Transportation Allowance: ");
        double comm = d("Communication Allowance: ");
        System.out.println("--- Deductions ---");
        double sss = d("SSS Contribution: ");
        double phil = d("PhilHealth Contribution: ");
        double pag = d("PAG-IBIG Contribution: ");
        double tax = d("Withholding Tax: ");
        double other = d("Other Deductions: ");

        double hourly = salary / 160, daily = salary / 20;
        double regPay = reg * hourly;
        double otPay = ot * (hourly * 1.25);
        double absDed = absent * daily;
        double allow = rice + trans + comm;
        double gross = regPay + otPay + allow;
        double totalDed = sss + phil + pag + tax + other + absDed;
        double net = gross - totalDed;

        System.out.println();
        line();
        System.out.println("         *** Smart Employee Payslip ***");
        line();
        System.out.println("Employee Details");
        System.out.printf("  %-14s: %s%n  %-14s: %s%n  %-14s: %s%n", "Name", name, "Employee ID", id, "Department", dept);
        System.out.println("-".repeat(48));
        System.out.println("Payroll Summary");
        System.out.printf("  %-14s: %s to %s%n  %-14s: %s%n", "Pay Period", start, end, "Payout Date", payout);
        System.out.println("-".repeat(48));
        System.out.println("Earnings");
        row("Regular Pay", regPay); row("Overtime Pay", otPay);
        row("Total Allowances", allow); row("Gross Pay", gross);
        System.out.println("-".repeat(48));
        System.out.println("Allowances Breakdown");
        row("Rice Allowance", rice); row("Transportation Allowance", trans); row("Communication Allowance", comm);
        System.out.println("-".repeat(48));
        System.out.println("Deductions");
        row("SSS", sss); row("PhilHealth", phil); row("PAG-IBIG", pag); row("Withholding Tax", tax);
        row("Absence Deduction", absDed); row("Other Deductions", other); row("Total Deductions", totalDed);
        line();
        row("NET PAY", net);
        line();
    }
}
