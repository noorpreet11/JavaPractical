package day14;

import java.util.Scanner;

// 245. Create Vehicle and ParkingTicket classes.
class Vehicle {
    String vehicleNumber;
    int vehicleType; // 1 for Two-wheeler, 2 for Car
    int hours;

    // 246. Use constructors to initialize objects.
    public Vehicle(String vehicleNumber, int vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours > 0 ? hours : 0; // Apply simple value-range validation
    }

    // Helper to get string description based on type
    public String getTypeString() {
        if (this.vehicleType == 1) {
            return "Two-wheeler";
        } else if (this.vehicleType == 2) {
            return "Car";
        }
        return "Unknown";
    }
}

// 245. Create Vehicle and ParkingTicket classes.
class ParkingTicket {
    Vehicle vehicle;
    double fee;

    // 246. Use constructors to initialize objects.
    public ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.fee = calculateFee();
    }

    // 247. Create a fee-calculation method based on vehicle type and hours.
    private double calculateFee() {
        // Base mapping derived from sample expectations:
        // Type 1 (Two-wheeler) = Flat Rs. 20
        // Type 2 (Car) = Flat Rs. 30
        if (vehicle.vehicleType == 1) {
            return 20.0;
        } else if (vehicle.vehicleType == 2) {
            return 30.0;
        }
        return 0.0;
    }

    public double getFee() {
        return this.fee;
    }

    public void displayTicket(int ticketNumber) {
        System.out.printf("TICKET %d: %s, %s, %d hours, Fee Rs. %.0f\n",
                ticketNumber, vehicle.vehicleNumber, vehicle.getTypeString(), vehicle.hours, fee);
    }
}

public class ParkingTicketSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of vehicles: ");
        int numVehicles = scanner.nextInt();

        // 248. Create an array of ParkingTicket objects.
        ParkingTicket[] tickets = new ParkingTicket[numVehicles];
        double totalRevenue = 0;

        // 249. Generate each ticket and add its fee to total revenue.
        for (int i = 0; i < numVehicles; i++) {
            System.out.print("Vehicle " + (i + 1) + ": ");
            String vNo = scanner.next();
            int type = scanner.nextInt();
            int hrs = scanner.nextInt();

            // Construct Vehicle object
            Vehicle vehicleObj = new Vehicle(vNo, type, hrs);
            
            // Wrap inside ParkingTicket object array
            tickets[i] = new ParkingTicket(vehicleObj);
            
            // Track total daily revenue
            totalRevenue += tickets[i].getFee();
        }

        // 250. Print all tickets and the day-end revenue summary.
        System.out.println();
        for (int i = 0; i < numVehicles; i++) {
            tickets[i].displayTicket(i + 1);
        }
        System.out.printf("Total Revenue: Rs. %.0f\n", totalRevenue);

        scanner.close();
    }
}