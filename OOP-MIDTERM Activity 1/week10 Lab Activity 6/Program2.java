import java.util.ArrayList;
import java.util.Scanner;

public class Program2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<PatientWithAge> patients = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n===== HOSPITAL INDOOR PATIENT DATABASE =====");
            System.out.println("1. Insert New Patient");
            System.out.println("2. Display all Patient");
            System.out.println("3. Display pediatric patient");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            switch (sc.nextLine().trim()) {
                case "1":
                    PatientWithAge p = new PatientWithAge();
                    p.enterInfo(sc);
                    patients.add(p);
                    System.out.println("Patient added.");
                    break;
                case "2":
                    if (patients.isEmpty()) System.out.println("No patients in the database.");
                    for (PatientWithAge x : patients) x.display();
                    break;
                case "3":
                    boolean found = false;
                    for (PatientWithAge x : patients)
                        if (x.isPediatric()) { x.display(); found = true; }
                    if (!found) System.out.println("No pediatric patients (under 12) found.");
                    break;
                case "4":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Enter 1 to 4.");
            }
        }
        System.out.println("Goodbye!");
    }
}

/** Java has no struct, so a small class holds year, month and day. */
class MyDate {
    int year, month, day;

    void read(Scanner sc) {
        year = Helper.readInt(sc, "  Year : ", 1900, 2100);
        month = Helper.readInt(sc, "  Month: ", 1, 12);
        day = Helper.readInt(sc, "  Day  : ", 1, 31);
    }

    @Override
    public String toString() { return String.format("%04d-%02d-%02d", year, month, day); }
}

/** Base class: name, admission date, disease, discharge date. */
class Patient {
    protected String name, disease;
    protected MyDate admission = new MyDate(), discharge = new MyDate();

    void enterInfo(Scanner sc) {
        System.out.print("1. Name of the patient: ");
        name = sc.nextLine().trim();
        System.out.println("2. Date of admission:");
        admission.read(sc);
        System.out.print("3. Disease: ");
        disease = sc.nextLine().trim();
        System.out.println("4. Date of discharge:");
        discharge.read(sc);
    }

    void display() {
        System.out.println("------------------------------------");
        System.out.println("Name              : " + name);
        System.out.println("Date of admission : " + admission);
        System.out.println("Disease           : " + disease);
        System.out.println("Date of discharge : " + discharge);
    }
}

/** Derived class: adds the patient's age. */
class PatientWithAge extends Patient {
    private int age;

    @Override
    void enterInfo(Scanner sc) {
        super.enterInfo(sc);
        age = Helper.readInt(sc, "5. Age: ", 0, 150);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Age               : " + age);
    }

    boolean isPediatric() { return age < 12; }
}

class Helper {
    static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= min && v <= max) return v;
                System.out.println("  Enter a value from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a whole number.");
            }
        }
    }
}
