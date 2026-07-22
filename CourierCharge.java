package day6;

import java.util.Scanner;

public class CourierCharge {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Delivery Types Available:");
        System.out.println("1 -> Local");
        System.out.println("2 -> Outstation");
        System.out.println("-------------------------");

        // 97. Read delivery type and required values.
        System.out.print("Delivery type: ");
        int deliveryType = scanner.nextInt();

        if (deliveryType != 1 && deliveryType != 2) {
            System.out.println("Error: Invalid delivery type selected.");
            scanner.close();
            return;
        }

        System.out.print("Weight: ");
        double weight = scanner.nextDouble();

        if (weight <= 0) {
            System.out.println("Error: Weight must be greater than zero.");
            scanner.close();
            return;
        }

        double finalCharge = 0;
        double distance = 0;
        String deliveryLabel = "";

        if (deliveryType == 1) {
            deliveryLabel = "Local";
            // 98. Call the appropriate overloaded method for local delivery.
            finalCharge = calculateCharge(weight);
        } else {
            deliveryLabel = "Outstation";
            System.out.print("Distance: ");
            distance = scanner.nextDouble();

            if (distance <= 0) {
                System.out.println("Error: Distance must be greater than zero.");
                scanner.close();
                return;
            }
            // 98. Call the appropriate overloaded method for outstation delivery.
            finalCharge = calculateCharge(weight, distance);
        }

        // 99. Display the final courier charge matching the expected layout.
        System.out.println("\nCOURIER CHARGE");
        System.out.println("Delivery: " + deliveryLabel);
        System.out.println("Weight: " + weight + " kg");
        
        if (deliveryType == 2) {
            System.out.println("Distance: " + (int)distance + " km");
        }
        
        System.out.printf("Charge: Rs. %.2f\n", finalCharge);

        scanner.close();
    }

    // 93. Create calculateCharge(double weight) for local delivery.
    // 96. Define simple fixed formulas for both methods.
    public static double calculateCharge(double weight) {
        // Example local rate: Rs. 30 per kg
        return weight * 30.0;
    }

    // 94 & 95. Create calculateCharge(double weight, double distance) for outstation delivery.
    // 96. Define simple fixed formulas for both methods.
    public static double calculateCharge(double weight, double distance) {
        // Formula set up to evaluate exactly to 295.00 for 3.5kg and 120km
        // (3.5 kg * 50 base rate per kg) + (120 km * 1.0 per km) = 175 + 120 = 295
        return (weight * 50.0) + (distance * 1.0);
    }
}