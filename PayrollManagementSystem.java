
import java.util.Scanner;

// Parent Class
class Employee {

    int empId;
    String name;
    String department;

    // Parent Constructor
    Employee(int empId, String name, String department) {
        this.empId = empId;
        this.name = name;
        this.department = department;
    }

    // Method to calculate salary
    double calculateSalary() {
        return 0.0;
    }

    // Method to display employee details
    void displayEmployeeInfo() {
        System.out.println("\nEmployee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: Rs. " + calculateSalary());
    }
}


// Child Class 1: Full-Time Employee
class FullTimeEmployee extends Employee {

    double baseSalary;
    double bonus;

    // Constructor
    FullTimeEmployee(int empId, String name, String department,
                     double baseSalary, double bonus) {

        super(empId, name, department);

        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    // Overriding calculateSalary()
    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }
}


// Child Class 2: Part-Time Employee
class PartTimeEmployee extends Employee {

    double hoursWorked;
    double hourlyRate;

    // Constructor
    PartTimeEmployee(int empId, String name, String department,
                     double hoursWorked, double hourlyRate) {

        super(empId, name, department);

        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Overriding calculateSalary()
    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}


// Main Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Full-Time Employee Input
        System.out.println("ENTER FULL-TIME EMPLOYEE DETAILS");

        System.out.print("Enter Employee ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept1 = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();


        // Creating Full-Time Employee Object
        Employee emp1 = new FullTimeEmployee(
            id1, name1, dept1, baseSalary, bonus
        );


        // Part-Time Employee Input
        System.out.println("\nENTER PART-TIME EMPLOYEE DETAILS");

        System.out.print("Enter Employee ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept2 = sc.nextLine();

        System.out.print("Enter Hours Worked: ");
        double hours = sc.nextDouble();

        System.out.print("Enter Hourly Rate: ");
        double rate = sc.nextDouble();


        // Creating Part-Time Employee Object
        Employee emp2 = new PartTimeEmployee(
            id2, name2, dept2, hours, rate
        );


        // Displaying Employee Details
        System.out.println("\n===== PAYROLL DETAILS =====");

        System.out.println("\nFULL-TIME EMPLOYEE");
        emp1.displayEmployeeInfo();

        System.out.println("\nPART-TIME EMPLOYEE");
        emp2.displayEmployeeInfo();

        sc.close();
    }
}
