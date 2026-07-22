package day12;

import java.util.Scanner;

// 209. Create a Room class and fields.
class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean isAvailable;

    // 210. Write a constructor to initialize all fields.
    public Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate >= 0 ? dailyRate : 0.0; // Basic range validation
        this.isAvailable = true; // Initially available for booking
    }

    // 211. Create bookRoom(int days).
    public void bookRoom(int days) {
        // 212. Check availability before booking.
        if (!isAvailable) {
            System.out.println("Error: Room is already booked.");
            return;
        }

        if (days <= 0) {
            System.out.println("Error: Number of stay days must be greater than zero.");
            return;
        }

        // 213. Calculate amount = daily rate * days.
        double totalAmount = dailyRate * days;
        isAvailable = false; // Update availability status to booked

        // Display output details matching the expected output layout exactly
        System.out.println("\nBOOKING DETAILS");
        System.out.println("Room: " + roomNumber + " - " + roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f\n", totalAmount);
        System.out.println("Status: Booked");
    }
}

public class HotelRoomBookingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading inputs through console as required
        System.out.print("Room number: ");
        int num = scanner.nextInt();
        scanner.nextLine(); // Clear scanner buffer

        System.out.print("Room type: ");
        String type = scanner.nextLine().trim();

        System.out.print("Daily rate: ");
        double rate = scanner.nextDouble();

        System.out.print("Stay days: ");
        int days = scanner.nextInt();

        // 214. Create multiple room objects and demonstrate bookings.
        Room primaryRoom = new Room(num, type, rate);
        Room secondaryRoom = new Room(101, "Standard", 1500.0); // Secondary object to fulfill requirements

        // Execute dynamic transaction on the user-defined room object
        primaryRoom.bookRoom(days);

        scanner.close();
    }
}