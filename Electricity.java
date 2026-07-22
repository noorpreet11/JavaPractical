package day6;

import java.util.Scanner;

public class Electricity {

    // 108. Simple per-unit rate used across the methods
    private static final double RATE_PER_UNIT = 6.00;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Consumer Types Available:");
        System.out.println("1 -> Room");
        System.out.println("2 -> Laboratory");
        System.out.println("-------------------------");

        // 109. Read category and values.
        System.out.print("Consumer type (1 or 2): ");
        int choice = scanner.nextInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Error: Invalid consumer type.");
            scanner.close();
            return;
        }

        System.out.print("Units: ");
        int units = scanner.nextInt();

        if (units < 0) {
            System.out.println("Error: Units consumed cannot be negative.");
            scanner.close();
            return;
        }

        String typeLabel = "";
        double energyCharge = units * RATE_PER_UNIT;
        double equipmentCharge = 0.0;
        double totalCost = 0.0;

        // 110. Call the correct overloaded method based on the category.
        if (choice == 1) {
            typeLabel = "Room";
            totalCost = calculateBill(units);
        } else {
            typeLabel = "Laboratory";
            System.out.print("Fixed equipment charge: ");
            equipmentCharge = scanner.nextDouble();

            if (equipmentCharge < 0) {
                System.out.println("Error: Equipment charge cannot be negative.");
                scanner.close();
                return;
            }
            totalCost = calculateBill(units, equipmentCharge);
        }

        // 111. Print the final bill amount matching the expected layout.
        System.out.println("\nELECTRICITY ESTIMATE");
        System.out.println("Type: " + typeLabel);
        System.out.printf("Energy Charge: Rs. %.2f\n", energyCharge);
        
        if (choice == 2) {
            System.out.printf("Equipment Charge: Rs. %.2f\n", equipmentCharge);
        }
        
        System.out.printf("Total Cost: Rs. %.2f\n", totalCost);

        scanner.close();
    }

    // 106. Create calculateBill(int units) for Room.
    public static double calculateBill(int units) {
        return units * RATE_PER_UNIT;
    }

    // 107. Create calculateBill(int units, double equipmentCharge) for Laboratory.
    public static double calculateBill(int units, double equipmentCharge) {
        return (units * RATE_PER_UNIT) + equipmentCharge;
    }
}