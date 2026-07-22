package day10;

import java.util.Scanner;

public class NameFormatter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 179. Read first, middle and last name separately.
        System.out.print("First name: ");
        String firstInput = scanner.nextLine();

        System.out.print("Middle name: ");
        String middleInput = scanner.nextLine();

        System.out.print("Last name: ");
        String lastInput = scanner.nextLine();

        // 180. Trim each input.
        String first = firstInput.trim();
        String middle = middleInput.trim();
        String last = lastInput.trim();

        // Simple validation to ensure names are not empty
        if (first.isEmpty() || last.isEmpty()) {
            System.out.println("Error: First name and Last name cannot be empty.");
            scanner.close();
            return;
        }

        // 181. Convert the first letter of each part to uppercase.
        // Also captures the remaining substring to make the name look uniform.
        String cleanFirst = Character.toUpperCase(first.charAt(0)) + first.substring(1).toLowerCase();
        String cleanLast = Character.toUpperCase(last.charAt(0)) + last.substring(1).toLowerCase();
        
        String cleanMiddle = "";
        if (!middle.isEmpty()) {
            cleanMiddle = Character.toUpperCase(middle.charAt(0)) + middle.substring(1).toLowerCase();
        }

        // 182. Combine the cleaned parts into a full name.
        String formattedName;
        if (!cleanMiddle.isEmpty()) {
            formattedName = cleanFirst + " " + cleanMiddle + " " + cleanLast;
        } else {
            formattedName = cleanFirst + " " + cleanLast;
        }

        // 183. Create initials from the first characters (e.g., M. N. Yadav).
        String initialFormat;
        char firstInitial = Character.toUpperCase(first.charAt(0));
        char lastInitial = Character.toUpperCase(last.charAt(0));

        if (!middle.isEmpty()) {
            char middleInitial = Character.toUpperCase(middle.charAt(0));
            initialFormat = firstInitial + ". " + middleInitial + ". " + cleanLast;
        } else {
            initialFormat = firstInitial + ". " + cleanLast;
        }

        // 184. Print both formatted outputs matching the expected format exactly.
        System.out.println("\nFormatted Name: " + formattedName);
        System.out.println("Initial Format: " + initialFormat);

        scanner.close();
    }
}