import java.util.Scanner;

class Employee {
    int empId;
    String empName;
    double basicSalary;
    double hra, da, pf, netSalary;

    void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID: ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        empName = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();
    }

    void calculateSalary() {
        hra = basicSalary * 0.20;   // 20% HRA
        da = basicSalary * 0.10;    // 10% DA
        pf = basicSalary * 0.08;    // 8% PF

        netSalary = basicSalary + hra + da - pf;
    }

    void displaySalarySlip() {
        System.out.println("\n========== SALARY SLIP ==========");
        System.out.println("Employee ID      : " + empId);
        System.out.println("Employee Name    : " + empName);
        System.out.println("Basic Salary     : " + basicSalary);
        System.out.println("HRA (20%)        : " + hra);
        System.out.println("DA (10%)         : " + da);
        System.out.println("PF (8%)          : " + pf);
        System.out.println("---------------------------------");
        System.out.println("Net Salary       : " + netSalary);
        System.out.println("=================================");
    }
}

public class EmployeeSalarySystem {
    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.getDetails();
        emp.calculateSalary();
        emp.displaySalarySlip();
    }
}