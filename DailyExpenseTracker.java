package day7;

import java.util.Scanner;

public class DailyExpenseTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 125. Create a double array of size 7.
        double[] expenses = new double[7];

        // 126. Read the expense for each day.
        System.out.print("Expenses: ");
        for (int i = 0; i < 7; i++) {
            while (true) {
                double val = scanner.nextDouble();
                if (val >= 0) {
                    expenses[i] = val;
                    break;
                } else {
                    System.out.println("Error: Expenses cannot be negative. Re-enter value:");
                }
            }
        }

        // 127. Read the daily budget limit.
        System.out.print("Daily budget limit: ");
        double budgetLimit = scanner.nextDouble();

        if (budgetLimit < 0) {
            System.out.println("Error: Budget limit cannot be negative.");
            scanner.close();
            return;
        }

        double totalSpending = 0;
        int daysAboveBudget = 0;

        // 128. Traverse the array to calculate total and count over-budget days.
        for (int i = 0; i < 7; i++) {
            totalSpending += expenses[i];
            if (expenses[i] > budgetLimit) {
                daysAboveBudget++;
            }
        }

        // 129. Calculate average spending.
        double averageDailySpending = totalSpending / 7.0;

        // 130. Print each day's expense and the final summary.
        System.out.println("\nEXPENSE REPORT");
        System.out.printf("Total Spending: Rs. %.2f\n", totalSpending);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", averageDailySpending);
        System.out.println("Days Above Budget: " + daysAboveBudget);

        scanner.close();
    }
}