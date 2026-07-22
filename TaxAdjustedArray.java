package day8;

import java.util.Scanner;

public class TaxAdjustedArray {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 143. Read the number of items and original prices.
        System.out.print("Number of items: ");
        int numItems = scanner.nextInt();

        if (numItems <= 0) {
            System.out.println("Error: Number of items must be greater than zero.");
            scanner.close();
            return;
        }

        double[] originalPrices = new double[numItems];
        System.out.print("Prices: ");
        for (int i = 0; i < numItems; i++) {
            while (true) {
                double price = scanner.nextDouble();
                if (price >= 0) {
                    originalPrices[i] = price;
                    break;
                } else {
                    System.out.println("Error: Price cannot be negative.");
                    System.out.print("Re-enter price for item " + (i + 1) + ": ");
                }
            }
        }

        System.out.print("GST percentage: ");
        double gstPercentage = scanner.nextDouble();

        if (gstPercentage < 0) {
            System.out.println("Error: GST percentage cannot be negative.");
            scanner.close();
            return;
        }

        // 144. Call addTax(double[] prices, double taxRate) to get the new array.
        double[] adjustedPrices = addTax(originalPrices, gstPercentage);

        // 148. Display original and adjusted arrays side by side (matching the expected layout).
        System.out.print("\nORIGINAL PRICES: ");
        for (double price : originalPrices) {
            System.out.printf("%.2f ", price);
        }
        System.out.println();

        System.out.print("GST-ADJUSTED PRICES: ");
        for (double price : adjustedPrices) {
            System.out.printf("%.2f ", price);
        }
        System.out.println();

        scanner.close();
    }

    // 144. Create addTax(double[] prices, double taxRate).
    public static double[] addTax(double[] prices, double taxRate) {
        // 145. Inside the method, create a new array of the same length.
        double[] taxAdjusted = new double[prices.length];

        // 146. Use a loop to calculate and store tax-adjusted values.
        for (int i = 0; i < prices.length; i++) {
            taxAdjusted[i] = prices[i] + (prices[i] * taxRate / 100.0);
        }

        // 147. Return the new array.
        return taxAdjusted;
    }
}
