package day10;

import java.util.Scanner;

public class FeedbackAnalyzer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 173. Read the complete sentence using nextLine().
        System.out.print("Feedback: ");
        String feedback = scanner.nextLine();

        // 174. Convert it to lowercase for easier comparison.
        String lowerFeedback = feedback.toLowerCase();

        // 177. Maintain separate counters.
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int otherSymbols = 0;

        // 175. Traverse the String using charAt().
        for (int i = 0; i < lowerFeedback.length(); i++) {
            char ch = lowerFeedback.charAt(i);

            // 176. Use Character methods or conditions to classify each character.
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (ch == ' ') {
                spaces++;
            } else {
                otherSymbols++;
            }
        }

        // 178. Display all counts matching the exact expected output format.
        System.out.println("\nTEXT ANALYSIS");
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Other Symbols: " + otherSymbols);

        scanner.close();
    }
}