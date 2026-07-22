package day10;

import java.util.Scanner;

public class CollegeEmail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Email: ");
        String emailInput = scanner.nextLine();

        System.out.print("Required domain: ");
        String requiredDomain = scanner.nextLine();

       
        String email = emailInput.trim();
        requiredDomain = requiredDomain.trim();

        
        int firstAtPos = email.indexOf('@');

      
        int lastAtPos = email.lastIndexOf('@');

        boolean isValid = true;

       
        if (firstAtPos == -1) {
            isValid = false;
        } else if (firstAtPos == 0) {
            isValid = false;
        } else if (firstAtPos != lastAtPos) {
            isValid = false;
        } else if (!email.endsWith(requiredDomain)) {
            isValid = false;
        }

      
        System.out.println("\nEMAIL VALIDATION");
        System.out.println("Email: " + email);
        if (isValid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid college email");
        }

        scanner.close();
    }
}
