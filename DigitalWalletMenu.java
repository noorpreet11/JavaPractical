package day4;

import java.util.Scanner;

public class DigitalWalletMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Initial balance: Rs. ");
        double balance = scanner.nextDouble();

        if (balance < 0) {
            System.out.println("Error: Initial balance cannot be negative.");
            scanner.close();
            return;
        }

        int choice;

        System.out.println("\nDIGITAL WALLET");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add Money");
            System.out.println("2. Make a Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to add: ");
                    double addAmount = scanner.nextDouble();

                    if (addAmount <= 0) {
                        System.out.println("Error: Amount to add must be positive.");
                    } else {
                        balance += addAmount;
                        System.out.println("Money added successfully.");
                        // 73. Display the updated balance after every successful transaction.
                        System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    }
                    break;

                case 2:
                    System.out.print("Enter payment amount: ");
                    double paymentAmount = scanner.nextDouble();

                    if (paymentAmount <= 0) {
                        System.out.println("Error: Payment amount must be positive.");
                    } else if (paymentAmount > balance) {
                        System.out.println("Error: Insufficient balance.");
                    } else {
                        balance -= paymentAmount;
                        System.out.println("Payment completed.");

                        System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    }
                    break;

                case 3:
                    System.out.printf("Current Balance: Rs. %.2f\n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice! Please select an option between 1 and 4.");
            }

        } while (choice != 4);

    }
}