package day6;

import java.util.Scanner;

public class CampusAreaUtility {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Shape:");
        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circular Garden");
        System.out.print("Enter choice (1-3): ");

        int choice = scanner.nextInt();
        double calculatedArea = 0;
        String shapeName = "";

        if (choice < 1 || choice > 3) {
            System.out.println("Error: Invalid choice.");
            scanner.close();
            return;
        }

        if (choice == 1) {
            shapeName = "Square";
            System.out.print("Side: ");
            double side = scanner.nextDouble();
            if (side <= 0) {
                System.out.println("Error: Side must be greater than zero.");
                scanner.close();
                return;
            }
            calculatedArea = area(side);

        } else if (choice == 2) {
            shapeName = "Rectangle";
            System.out.print("Length: ");
            double length = scanner.nextDouble();
            System.out.print("Width: ");
            double width = scanner.nextDouble();
            if (length <= 0 || width <= 0) {
                System.out.println("Error: Dimensions must be greater than zero.");
                scanner.close();
                return;
            }
            calculatedArea = area(length, width);

        } else if (choice == 3) {
            shapeName = "Circular Garden";
            System.out.print("Radius: ");
            double radius = scanner.nextDouble();
            if (radius <= 0) {
                System.out.println("Error: Radius must be greater than zero.");
                scanner.close();
                return;
            }

            calculatedArea = area(radius, true);
        }

        System.out.println("\nAREA RESULT");
        System.out.println("Shape: " + shapeName);
        System.out.printf("Area: %.2f square units\n", calculatedArea);

        scanner.close();
    }

    public static double area(double side) {
        return side * side;
    }

    public static double area(double length, double width) {
        return length * width;
    }

    public static double area(double radius, boolean isCircle) {
        return Math.PI * radius * radius;
    }
}