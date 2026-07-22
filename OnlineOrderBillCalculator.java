package day2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Item price: ");
        double itemPrice = scanner.nextDouble();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();

        System.out.print("Delivery charge: ");
        double deliveryCharge = scanner.nextDouble();

        System.out.print("Discount percentage: ");
        double discountPercentage = scanner.nextDouble();

        if (itemPrice < 0 || quantity < 0 || deliveryCharge < 0 || discountPercentage < 0 || discountPercentage > 100) {
            System.out.println("Error: Invalid input values provided.");
            scanner.close();
            return;
        }

        double subtotal = itemPrice * quantity;

        double discountAmount = (subtotal * discountPercentage) / 100.0;

        double amountAfterDiscount = subtotal - discountAmount;

        double finalPayableAmount = amountAfterDiscount + deliveryCharge;

        // 34. Display a labelled bill summary.
        System.out.println("\nORDER BILL");
        System.out.printf("Subtotal: Rs. %.2f\n", subtotal);
        System.out.printf("Discount: Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f\n", finalPayableAmount);

       ;
    }
}