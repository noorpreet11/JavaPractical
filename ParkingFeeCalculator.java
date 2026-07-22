package day4;

import java.util.Scanner;

public class ParkingFeeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vehicle Types Available:");
        System.out.println("1 -> Two-wheeler");
        System.out.println("2 -> Car");
        System.out.println("-------------------------");

        System.out.print("Vehicle type: ");
        int vehicleType = scanner.nextInt();

        System.out.print("Parking hours: ");
        int hours = scanner.nextInt();

        if (hours < 1 || hours > 12) {
            System.out.println("Error: Hours must be between 1 and 12.");
            scanner.close();
            return;
        }

        if (vehicleType != 1 && vehicleType != 2) {
            System.out.println("Error: Invalid vehicle type selected.");
            scanner.close();
            return;
        }

        int totalFee = 0;
        String vehicleLabel = "";

        if (vehicleType == 1) {
            vehicleLabel = "Two-wheeler";

            if (hours == 1) {
                totalFee = 10;
            } else {
                totalFee = 10 + (hours - 1) * 5;
            }
        } else if (vehicleType == 2) {
            vehicleLabel = "Car";

            if (hours == 1) {
                totalFee = 20;
            } else {
                totalFee = 20 + (hours - 1) * 10;
            }
        }

        System.out.println("\nPARKING FEE");
        System.out.println("Vehicle: " + vehicleLabel);
        System.out.println("Hours: " + hours);
        System.out.println("Fee: Rs. " + totalFee);

        scanner.close();
    }
}
