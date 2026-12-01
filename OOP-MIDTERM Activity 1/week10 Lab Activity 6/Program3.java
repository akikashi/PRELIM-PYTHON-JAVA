public class Program3 {
    public static void main(String[] args) {
        Dean dean = new Dean("John Cena", 32000, "English");
        Executive exec = new Executive("Ronald McDonald", 42000, "Computer Science");

        System.out.println(dean);
        System.out.println("-------------------------------------------------");
        System.out.println(exec);
    }
}

class Professor {
    private String name;
    private double salary;

    Professor(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    String getName() { return name; }
    double getSalary() { return salary; }
}

class Dean extends Professor {
    private String department;

    Dean(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }

    // Shared by Dean and Executive so the Dean information is reused, not retyped
    protected String describe(String rank) {
        return "Status\n"
             + "Rank: " + rank + "\n"
             + "Name: " + getName() + "\n"
             + "Department: " + department + "\n"
             + "Salary: " + (long) getSalary();
    }

    @Override
    public String toString() { return describe("Dean"); }
}

class Executive extends Dean {
    Executive(String name, double salary, String department) {
        super(name, salary, department);
    }

    // Prints "Executive" followed by the information stored in the Dean superclass
    @Override
    public String toString() { return describe("Executive"); }
}
