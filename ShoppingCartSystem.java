package day14;

import java.util.Scanner;

// 233. Define CartItem fields and constructor.
class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    public CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice >= 0 ? unitPrice : 0.0; // Basic range validation
        this.quantity = quantity >= 0 ? quantity : 0;     // Basic range validation
    }

    // 234. Create updateQuantity(int quantity).
    public CartItem updateQuantity(int quantity) {
        if (quantity >= 0) {
            // 235. Use this.quantity to update the instance variable.
            this.quantity = quantity;
        } else {
            System.out.println("Error: Quantity cannot be negative.");
        }
        
        // 236. Return this from the method for chaining.
        return this;
    }

    // 237. Create calculateAmount().
    public double calculateAmount() {
        return this.unitPrice * this.quantity;
    }

    public void displayItem() {
        System.out.println("\nCART ITEM");
        System.out.println("Item: " + this.itemName);
        System.out.printf("Unit Price: Rs. %.2f\n", this.unitPrice);
        System.out.println("Updated Quantity: " + this.quantity);
        System.out.printf("Current Total: Rs. %.2f\n", calculateAmount());
    }
}

public class ShoppingCartSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading required console inputs
        System.out.print("Item: ");
        String name = scanner.nextLine().trim();

        System.out.print("Unit price: ");
        double price = scanner.nextDouble();

        System.out.print("Initial quantity: ");
        int initialQty = scanner.nextInt();

        System.out.print("Updated quantity: ");
        int updatedQty = scanner.nextInt();

        // Instantiate the object with standard parameters
        CartItem item = new CartItem(name, price, initialQty);

        // 238. Demonstrate chained calls and print the final amount.
        // We chain .updateQuantity() directly into .displayItem()
        item.updateQuantity(updatedQty).displayItem();

        scanner.close();
    }
}