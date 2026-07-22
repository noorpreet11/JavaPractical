package day3;

import java.util.Scanner;

public class TrainingFeedback {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Student name: ");
        String studentName = scanner.nextLine();

        System.out.print("Content rating: ");
        int contentRating = scanner.nextInt();

        System.out.print("Explanation rating: ");
        int explanationRating = scanner.nextInt();

        System.out.print("Practical rating: ");
        int practicalRating = scanner.nextInt();

        // Validation: Ensure all ratings fall within the valid 1-5 scale
        if (contentRating < 1 || contentRating > 5 ||
                explanationRating < 1 || explanationRating > 5 ||
                practicalRating < 1 || practicalRating > 5) {
            System.out.println("Error: Ratings must be between 1 and 5.");
            scanner.close();
            return;
        }

        int totalRating = contentRating + explanationRating + practicalRating;

        double averageRating = totalRating / 3.0;

        System.out.println("\nTRAINING FEEDBACK");

        System.out.println("Content: " + contentRating + "/5");
        System.out.println("Explanation: " + explanationRating + "/5");
        System.out.println("Practical Work: " + practicalRating + "/5");

        System.out.printf("Average Rating: %.2f/5\n", averageRating);

    }
}