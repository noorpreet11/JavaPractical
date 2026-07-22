package day2;

import java.util.Scanner;

public class SemesterResultCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int mark1, mark2, mark3, mark4, mark5;

        System.out.print("Marks in five subjects: ");
        mark1 = scanner.nextInt();
        mark2 = scanner.nextInt();
        mark3 = scanner.nextInt();
        mark4 = scanner.nextInt();
        mark5 = scanner.nextInt();

        if (mark1 < 0 || mark1 > 100 || mark2 < 0 || mark2 > 100 ||
                mark3 < 0 || mark3 > 100 || mark4 < 0 || mark4 > 100 ||
                mark5 < 0 || mark5 > 100) {
            System.out.println("Error: Marks should be between 0 and 100.");
            scanner.close();
            return;
        }

        int totalMarks = mark1 + mark2 + mark3 + mark4 + mark5;

        double percentage = (totalMarks * 100.0) / 500.0;

        boolean isPassed = percentage >= 40.0;

        System.out.println("\nSEMESTER RESULT");
        System.out.println("Total Marks: " + totalMarks + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Result: " + (isPassed ? "PASS" : "FAIL"));

        
    }
}