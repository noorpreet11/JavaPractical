package day8;

import java.util.Scanner;

public class MonthlySales {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 137. Create a double array of size 12.
        double[] sales = new double[12];

        // 138. Create a method to read monthly sales.
        readSales(sales, scanner);

        System.out.print("Target: ");
        double target = scanner.nextDouble();

        // Validate target value
        if (target < 0) {
            System.out.println("Error: Target cannot be negative.");
            scanner.close();
            return;
        }

        // Call individual calculation methods
        // 139. Create calculateTotal(double[] sales).
        double totalSales = calculateTotal(sales);
        
        // 140. Create calculateAverage(double[] sales).
        double averageSales = calculateAverage(sales);
        
        // 141. Create countTargetMonths(double[] sales, double target).
        int targetMonths = countTargetMonths(sales, target);

        // 142. Display annual, average and target-achievement results.
        System.out.println("\nSALES PERFORMANCE");
        System.out.printf("Annual Sales: Rs. %.2f\n", totalSales);
        System.out.printf("Average Monthly Sales: Rs. %.2f\n", averageSales);
        System.out.println("Months Achieving Target: " + targetMonths);

        scanner.close();
    }

    // Method to read monthly sales data
    public static void readSales(double[] sales, Scanner scanner) {
        System.out.print("Monthly sales: ");
        for (int i = 0; i < sales.length; i++) {
            while (true) {
                double val = scanner.nextDouble();
                if (val >= 0) {
                    sales[i] = val;
                    break;
                } else {
                    System.out.println("Error: Sales values cannot be negative.");
                    System.out.print("Re-enter value for month " + (i + 1) + ": ");
                }
            }
        }
    }

    // Method to calculate total annual sales
    public static double calculateTotal(double[] sales) {
        double total = 0;
        for (double sale : sales) {
            total += sale;
        }
        return total;
    }

    // Method to calculate average monthly sales
    public static double calculateAverage(double[] sales) {
        return calculateTotal(sales) / sales.length;
    }

    // Method to count months reaching target performance
    public static int countTargetMonths(double[] sales, double target) {
        int count = 0;
        for (double sale : sales) {
            if (sale >= target) {
                count++;
            }
        }
        return count;
    }
}