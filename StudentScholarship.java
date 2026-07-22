package day4;

import java.util.Scanner;

public class StudentScholarship {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Percentage: ");
        double percentage = scanner.nextDouble();

        System.out.print("Attendance: ");
        double attendance = scanner.nextDouble();

        if (percentage < 0 || percentage > 100 || attendance < 0 || attendance > 100) {
            System.out.println("\nACADEMIC DECISION");
            System.out.println("Validation: Error - Values must be between 0 and 100.");
            scanner.close();
            return;
        }

        String grade;
        if (percentage >= 85) {
            grade = "A";
        } else if (percentage >= 75) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }

        boolean isEligible = (percentage >= 85) && (attendance >= 90);

        System.out.println("\nACADEMIC DECISION");
        System.out.println("Grade: " + grade);
        System.out.println("Scholarship: " + (isEligible ? "Eligible" : "Not Eligible"));
        System.out.println("Validation: Input accepted");

    }
}