
import java.util.Scanner;

// Abstract parent class
abstract class Employee {

    int employeeId;
    String name;
    double grossSalary;
    double taxPercentage;

    // Constructor
    Employee(int employeeId, String name,
             double grossSalary, double taxPercentage) {

        this.employeeId = employeeId;
        this.name = name;
        this.grossSalary = grossSalary;
        this.taxPercentage = taxPercentage;
    }

    // Final method: tax calculation cannot be overridden
    final double tax() {
        return grossSalary * taxPercentage / 100;
    }

    // Abstract method
    abstract double netPay();

    // Display details
    void displayDetails() {

        System.out.println("\n===== PAYROLL DETAILS =====");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Type: " +
            this.getClass().getSimpleName());
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Tax Percentage: " + taxPercentage + "%");
        System.out.println("Tax Amount: " + tax());
        System.out.println("Net Pay: " + netPay());
    }
}

// Permanent Employee
class PermanentEmployee extends Employee {

    PermanentEmployee(int id, String name, double salary,
                      double taxPercentage) {

        super(id, name, salary, taxPercentage);
    }

    @Override
    double netPay() {

        double insurance = 1000;

        return grossSalary - tax() - insurance;
    }
}

// Contract Employee
class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, double salary,
                     double taxPercentage) {

        super(id, name, salary, taxPercentage);
    }

    @Override
    double netPay() {

        double allowance = 2000;

        return grossSalary - tax() + allowance;
    }
}

// Main class
public class PayrollDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== PAYROLL MANAGEMENT SYSTEM =====");

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Gross Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Tax Percentage: ");
        double taxPercentage = sc.nextDouble();

        if (id <= 0 || salary < 0 ||
            taxPercentage < 0 || taxPercentage > 100) {

            System.out.println("Invalid input!");
            sc.close();
            return;
        }

        System.out.println("\nSelect Employee Type:");
        System.out.println("1. Permanent Employee");
        System.out.println("2. Contract Employee");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        Employee emp;

        if (choice == 1) {

            emp = new PermanentEmployee(
                id, name, salary, taxPercentage);

        } else if (choice == 2) {

            emp = new ContractEmployee(
                id, name, salary, taxPercentage);

        } else {

            System.out.println("Invalid Employee Type!");
            sc.close();
            return;
        }

        emp.displayDetails();

        sc.close();
    }
}
