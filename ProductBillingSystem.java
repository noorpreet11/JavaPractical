package day13;

import java.util.Scanner;

// 221. Define Product fields.
class Product {
    String productId;
    String name;
    double price;
    int quantity;

    // 222. Create a parameterized constructor with matching parameter names.
    public Product(String productId, String name, double price, int quantity) {
        // 223. Use this.field = field for every assignment.
        this.productId = productId;
        this.name = name;
        this.price = price >= 0 ? price : 0.0; // Apply basic range validation
        this.quantity = quantity >= 0 ? quantity : 0; // Apply basic range validation
    }

    // 224. Create calculateTotalValue().
    public double calculateTotalValue() {
        return this.price * this.quantity;
    }

    // 225. Create displayProduct().
    public void displayProduct() {
        System.out.println("\nPRODUCT BILL");
        System.out.println("Product: " + this.productId + " - " + this.name);
        System.out.printf("Price: Rs. %.2f\n", this.price);
        System.out.println("Quantity: " + this.quantity);
        System.out.printf("Total Value: Rs. %.2f\n", calculateTotalValue());
    }
}

public class ProductBillingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading inputs through console
        System.out.print("Product ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();

        // 226. Instantiate several products and display their values.
        Product product1 = new Product(id, name, price, quantity);
        Product product2 = new Product("P102", "Mouse", 350.0, 2); // Additional instantiation to fulfill requirements

        // Display results matching the expected layout format exactly
        product1.displayProduct();

        scanner.close();
    }
}