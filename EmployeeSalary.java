package Lab3;

import java.util.Scanner;

class Employee {
    int id;
    String name;
    double basicSalary;
    double hra;       // House Rent Allowance
    double tca;       // Travel Cost Allowance
    double grossSalary;

    // Constructor
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;

        this.hra = basicSalary * 0.20;   // 20%
        this.tca = basicSalary * 0.10;   // 10%
        this.grossSalary = basicSalary + hra + tca;
    }

    void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Basic Salary: " + basicSalary +
                ", HRA: " + hra +
                ", TCA: " + tca +
                ", Gross Salary: " + grossSalary);
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); // clear buffer

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));

            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Basic Salary: ");
            double basic = sc.nextDouble();

            employees[i] = new Employee(id, name, basic);
        }

        System.out.println("\n--- Employee Salary Details ---");
        for (Employee emp : employees) {
            emp.display();
        }
    }
}

