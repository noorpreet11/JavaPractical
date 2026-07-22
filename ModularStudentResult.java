package day5;

import java.util.Scanner;

public class ModularStudentResult {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Marks: ");
        int m1 = scanner.nextInt();
        int m2 = scanner.nextInt();
        int m3 = scanner.nextInt();
        int m4 = scanner.nextInt();
        int m5 = scanner.nextInt();

        if (m1 < 0 || m1 > 100 || m2 < 0 || m2 > 100 || m3 < 0 || m3 > 100 || m4 < 0 || m4 > 100 || m5 < 0 || m5 > 100) {
            System.out.println("Error: Marks must be within the valid range of 0 to 100.");
            scanner.close();
            return;
        }

        int total = calculateTotal(m1, m2, m3, m4, m5);
        double percentage = calculatePercentage(total, 500);
        boolean passed = isPassed(percentage);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Status: " + (passed ? "PASS" : "FAIL"));

        scanner.close();
    }

    public static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    public static double calculatePercentage(int totalMarks, int maxMarks) {
        return (totalMarks * 100.0) / maxMarks;
    }

    public static boolean isPassed(double percentage) {
        return percentage >= 40.0;
    }
}