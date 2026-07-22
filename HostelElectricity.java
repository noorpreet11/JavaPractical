package day9;

import java.util.Scanner;

public class HostelElectricity {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 155. Create a 4 x 7 integer array.
        int[][] consumptionData = new int[4][7];

        System.out.println("Units for 4 rooms over 7 days:");

        // 156. Read units using nested loops.
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 7; j++) {
                while (true) {
                    int units = scanner.nextInt();
                    // Validation to ensure consumption units are non-negative
                    if (units >= 0) {
                        consumptionData[i][j] = units;
                        break;
                    } else {
                        System.out.println("Invalid input! Units cannot be negative.");
                        System.out.print("Re-enter units for Room " + (i + 1) + ", Day " + (j + 1) + ": ");
                    }
                }
            }
        }

        int totalHostelConsumption = 0;
        int[] roomTotals = new int[4];

        // Process the data array
        for (int i = 0; i < 4; i++) {
            int currentRoomSum = 0;
            // 157. For each room, calculate the sum of seven days.
            for (int j = 0; j < 7; j++) {
                currentRoomSum += consumptionData[i][j];
            }
            roomTotals[i] = currentRoomSum;
            
            // 158. Add each room total to the hostel total.
            totalHostelConsumption += currentRoomSum;
        }

        System.out.println(); // Space before output presentation

        // 159. Print room-wise weekly consumption.
        for (int i = 0; i < 4; i++) {
            System.out.println("Room " + (i + 1) + " Weekly Units: " + roomTotals[i]);
        }

        // 160. Print the overall hostel consumption.
        System.out.println("Total Hostel Consumption: " + totalHostelConsumption + " units");

        scanner.close();
    }
}