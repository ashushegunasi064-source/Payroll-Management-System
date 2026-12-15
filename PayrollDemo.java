
// Abstract parent class
abstract class Employee {

    int employeeId;
    String name;
    double grossSalary;

    // Constructor
    Employee(int employeeId, String name, double grossSalary) {

        this.employeeId = employeeId;
        this.name = name;
        this.grossSalary = grossSalary;
    }

    // Final method: common tax policy
    final double tax() {

        return grossSalary * 0.10;
    }

    // Abstract method
    abstract double netPay();

    // Display employee details
    void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax: " + tax());
        System.out.println("Net Pay: " + netPay());
    }
}

// Permanent Employee child class
class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary) {

        super(id, name, salary);
    }

    // Implementing abstract method
    @Override
    double netPay() {

        double insurance = 1000;

        return grossSalary - tax() - insurance;
    }
}

// Contract Employee child class
class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, double salary) {

        super(id, name, salary);
    }

    // Implementing abstract method
    @Override
    double netPay() {

        double allowance = 2000;

        return grossSalary - tax() + allowance;
    }
}

// Main class
public class PayrollDemo {

    public static void main(String[] args) {

        // Creating objects
        PermanentEmployee p1 =
            new PermanentEmployee(101, "Ravi", 50000);

        ContractEmployee c1 =
            new ContractEmployee(102, "Anu", 30000);

        System.out.println("===== PERMANENT EMPLOYEE =====");
        p1.displayDetails();

        System.out.println();

        System.out.println("===== CONTRACT EMPLOYEE =====");
        c1.displayDetails();
    }
}