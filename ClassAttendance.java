package day8;

import java.util.Scanner;

public class ClassAttendance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 131. Read the number of students.
        System.out.print("Number of students: ");
        int numStudents = scanner.nextInt();

        if (numStudents <= 0) {
            System.out.println("Error: Number of students must be greater than zero.");
            scanner.close();
            return;
        }

        // 132. Create an array of that size.
        double[] attendance = new double[numStudents];

        // 136. Call all methods from main() and print the results.
        // 133. Call method to fill the array.
        readAttendance(attendance, scanner);

        // 134. Call method to calculate the class average.
        double average = calculateAverage(attendance);

        // 135. Call method to count students whose attendance is below 75%.
        int shortageCount = countShortage(attendance, 75.0);

        // Display results matching the expected output layout exactly.
        System.out.println("\nCLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%\n", average);
        System.out.println("Students Below 75%: " + shortageCount);

        scanner.close();
    }

    // 133. Create readAttendance(double[] values) to fill the array.
    public static void readAttendance(double[] values, Scanner scanner) {
        System.out.print("Attendance: ");
        for (int i = 0; i < values.length; i++) {
            while (true) {
                double val = scanner.nextDouble();
                // Apply range validation for percentage values (0 to 100)
                if (val >= 0 && val <= 100) {
                    values[i] = val;
                    break;
                } else {
                    System.out.println("Invalid input! Percentage must be between 0 and 100.");
                    System.out.print("Re-enter value for student " + (i + 1) + ": ");
                }
            }
        }
    }

    // 134. Create calculateAverage(double[] values).
    public static double calculateAverage(double[] values) {
        double sum = 0;
        for (double val : values) {
            sum += val;
        }
        return sum / values.length;
    }

    // 135. Create countShortage(double[] values, double limit).
    public static int countShortage(double[] values, double limit) {
        int count = 0;
        for (double val : values) {
            if (val < limit) {
                count++;
            }
        }
        return count;
    }
}