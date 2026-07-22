package day12;

import java.util.Scanner;

// 215. Create an Enrollment class.
class Enrollment {
    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

    // 216. Write a complete constructor.
    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee, String paymentStatus) {
        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee >= 0 ? fee : 0.0; // Apply basic range validation
        this.paymentStatus = paymentStatus;
    }

    // 217. Write a shorter constructor without payment status.
    public Enrollment(String enrollmentId, String learnerName, String courseName, double fee) {
        // 218. Use this() to call the complete constructor with a default status.
        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }

    // 220. Display enrollment summaries.
    public void displaySummary() {
        System.out.println("\nENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f\n", fee);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

public class CourseEnrollmentSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading sample inputs through console
        System.out.print("Enrollment ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Learner: ");
        String learner = scanner.nextLine().trim();

        System.out.print("Course: ");
        String course = scanner.nextLine().trim();

        System.out.print("Fee: ");
        double fee = scanner.nextDouble();
        scanner.nextLine(); // Clear scanner buffer

        // 219. Create objects using both constructors.
        // Object 1: Uses the shorter constructor (chained to supply default "Pending" status)
        Enrollment enrollment1 = new Enrollment(id, learner, course, fee);

        // Object 2: Demonstration object using the complete constructor explicitly
        Enrollment enrollment2 = new Enrollment("E102", "Rohit", "Python Core", 8000.0, "Paid");

        // 220. Display the enrollment summaries matching the expected layout format
        enrollment1.displaySummary();

        scanner.close();
    }
}