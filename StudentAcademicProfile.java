package day11;

import java.util.Scanner;

// Defining the Student class as required
class Student {
    // 185. Define instance variables in Student.
    int rollNo;
    String name;
    int marks;
    int attendance;

    // 186. Create a method readData() or assignData() to set values.
    public void readData(int rollNo, String name, int marks, int attendance) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    // 187. Create calculateResult() to determine pass/fail.
    public String calculateResult() {
        // Marks >= 40 is considered a PASS based on standard practical trends
        if (this.marks >= 40) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }

    // 188. Create displayProfile() to print the object state.
    public void displayProfile() {
        System.out.printf("%d - %s - Marks: %d - Attendance: %d%% - %s\n", 
            rollNo, name, marks, attendance, calculateResult());
    }
}

public class StudentAcademicProfile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of students: ");
        int n = scanner.nextInt();

        
        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            int roll = scanner.nextInt();
            String name = scanner.next();
            int marks = scanner.nextInt();
            int attendance = scanner.nextInt();

            students[i] = new Student();
            // 190. Call methods for every object to assign values.
            students[i].readData(roll, name, marks, attendance);
        }

        // Displaying results matching the expected layout format exactly.
        System.out.println("\nSTUDENT PROFILES");
        for (int i = 0; i < n; i++) {
            // 190. Call methods for every object to display profiles.
            students[i].displayProfile();
        }

        scanner.close();
    }
}