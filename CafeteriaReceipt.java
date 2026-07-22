package day3;

import java.util.Scanner;

public class CafeteriaReceipt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Item name: ");
        String itemName = scanner.nextLine();

        System.out.print("Unit price: ");
        double unitPrice = scanner.nextDouble();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();

        System.out.print("GST rate: ");
        double gstRate = scanner.nextDouble();

        if (unitPrice < 0 || quantity < 0 || gstRate < 0) {
            System.out.println("Error: Input values cannot be negative.");
            scanner.close();
            return;
        }

        double subtotal = unitPrice * quantity;

        double gstAmount = (subtotal * gstRate) / 100.0;

        double grandTotal = subtotal + gstAmount;

        System.out.println("\nCAFETERIA RECEIPT");
        System.out.println("Item: " + itemName);
        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("GST: Rs. %.2f\n", gstAmount);
        System.out.printf("Grand Total: Rs. %.2f\n", grandTotal);

    }
}