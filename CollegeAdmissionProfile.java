package day3;

import java.util.Scanner;

public class CollegeAdmissionProfile {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Roll number: ");
        int rollNumber = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Programme: ");
        String programme = scanner.nextLine();

        System.out.print("Semester: ");
        int semester = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("City: ");
        String city = scanner.nextLine();

        if (rollNumber <= 0 || semester < 1 || semester > 8) {
            System.out.println("Error: Invalid Roll Number or Semester value.");
            scanner.close();
            return;
        }

        System.out.println("\nADMISSION PROFILE");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Programme: " + programme);
        System.out.println("Semester: " + semester);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);

    }
}