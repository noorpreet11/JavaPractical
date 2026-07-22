package day7;

import java.util.Scanner;

public class MarksDashboard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 118. Create an integer array of size 5.
        int[] marks = new int[5];

        System.out.print("Total: ");

        // 119. Read one mark for each subject and validate 0--100.
        for (int i = 0; i < 5; i++) {
            while (true) {
                int inputMark = scanner.nextInt();
                if (inputMark >= 0 && inputMark <= 100) {
                    marks[i] = inputMark;
                    break; // Valid input, move to next subject
                } else {
                    System.out.println("Invalid input! Marks must be between 0 and 100.");
                    System.out.print("Re-enter marks for subject " + (i + 1) + ": ");
                }
            }
        }

        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;

        // 120. Traverse the array once to calculate total.
        // 121 & 122. During the same traversal, count passed and failed subjects using 40 as passing marks.
        for (int i = 0; i < 5; i++) {
            total += marks[i];
            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }

        // 123. Calculate average after the loop.
        double average = total / 5.0;

        // 124. Display all marks and the summary matching the expected layout.
        System.out.println("\nMARKS DASHBOARD");
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Passed Subjects: " + passedSubjects);
        System.out.println("Failed Subjects: " + failedSubjects);

        scanner.close();
    }
}