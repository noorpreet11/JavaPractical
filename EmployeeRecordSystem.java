package day12;

import java.util.Scanner;

// 203. Create an Employee class with ID, name, department and salary.
class Employee {
    int id;
    String name;
    String department;
    double salary;

    // 204. Write a default constructor that assigns safe default values.
    public Employee() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "Not Assigned";
        this.salary = 0.0;
        System.out.println("Employee 1: Default record created");
    }

    // 205. Write a two-parameter constructor (Name and Salary).
    public Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary > 0 ? salary : 0.0; // Apply basic range validation
    }

    // 206. Write a complete parameterized constructor.
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary > 0 ? salary : 0.0; // Apply basic range validation
    }

    // Method to print the state of the object depending on the required output style
    public void display(int objectNumber) {
        if (objectNumber == 2) {
            System.out.printf("Employee 2: %s, Rs. %.2f\n", name, salary);
        } else if (objectNumber == 3) {
            System.out.printf("Employee 3: %d, %s, %s, Rs. %.2f\n", id, name, department, salary);
        }
    }
}

public class EmployeeRecordSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Reading inputs dynamically to support console features ---
        
        // Data for Employee 2 (Two-parameter constructor)
        System.out.println("Enter details for Employee 2:");
        System.out.print("Name: ");
        String name2 = scanner.nextLine().trim();
        System.out.print("Salary: ");
        double salary2 = scanner.nextDouble();
        scanner.nextLine(); // Clear scanner buffer

        // Data for Employee 3 (Complete constructor)
        System.out.println("\nEnter details for Employee 3:");
        System.out.print("ID: ");
        int id3 = scanner.nextInt();
        scanner.nextLine(); // Clear scanner buffer
        System.out.print("Name: ");
        String name3 = scanner.nextLine().trim();
        System.out.print("Department: ");
        String dept3 = scanner.nextLine().trim();
        System.out.print("Salary: ");
        double salary3 = scanner.nextDouble();

        System.out.println("\n--- OUTPUT RESULTS ---");

        // 207. Create one object using each constructor.
        Employee emp1 = new Employee(); // Invokes default constructor
        Employee emp2 = new Employee(name2, salary2);
        Employee emp3 = new Employee(id3, name3, dept3, salary3);

        // 208. Display all objects to compare initialization.
        emp2.display(2);
        emp3.display(3);

    }
}