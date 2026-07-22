package day11;

import java.util.Scanner;

// Defining the BankAccount class as required
class BankAccount {
    // 191. Define the three instance variables.
    int accountNumber;
    String holderName;
    double balance;

    // Helper method to set initial account data
    public void initializeAccount(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        if (openingBalance >= 0) {
            this.balance = openingBalance;
        } else {
            this.balance = 0;
            System.out.println("Opening balance cannot be negative. Set to 0.0");
        }
    }

    // 192. Create deposit(double amount) and validate positive amount.
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }

    // 193. Create withdraw(double amount) and check sufficient balance.
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Error: Insufficient balance for withdrawal.");
        } else {
            balance -= amount;
        }
    }

    // 194. Create displayAccount().
    public void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", balance);
    }
}

public class BankOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 195. Create two account objects in main().
        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount(); // Second required object instantiation

        // Reading inputs through console for the primary sample transaction profile
        System.out.print("Account number: ");
        int accNum = scanner.nextInt();
        scanner.nextLine(); // Clear scanner buffer

        System.out.print("Holder: ");
        String name = scanner.nextLine();

        System.out.print("Opening balance: ");
        double openingBal = scanner.nextDouble();

        System.out.print("Deposit: ");
        double depAmount = scanner.nextDouble();

        System.out.print("Withdrawal: ");
        double withAmount = scanner.nextDouble();

        // 196. Perform sample transactions and display updated balances.
        account1.initializeAccount(accNum, name, openingBal);
        account1.deposit(depAmount);
        account1.withdraw(withAmount);

        // Display summary layout matches the target report exactly
        account1.displayAccount();

        // Optional initialization setup for the second required test object 
        account2.initializeAccount(1002, "Dummy Account", 0.0);

        scanner.close();
    }
}