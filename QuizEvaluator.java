package day9;

import java.util.Scanner;

public class QuizEvaluator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 161. Create an answer-key character array.
        char[] answerKey = new char[10];
        
        // 162. Create a response array of the same length.
        char[] studentResponses = new char[10];

        // Read answer key options
        System.out.print("Answer key: ");
        for (int i = 0; i < 10; i++) {
            while (true) {
                String token = scanner.next().toUpperCase();
                char ch = token.charAt(0);
                if (ch >= 'A' && ch <= 'D') {
                    answerKey[i] = ch;
                    break;
                } else {
                    System.out.println("\nInvalid answer key option! Must be A, B, C, or D.");
                    System.out.print("Re-enter option for question " + (i + 1) + ": ");
                }
            }
        }

        // 163. Read each response and allow a special symbol (X) for unattempted.
        System.out.print("Student responses: ");
        for (int i = 0; i < 10; i++) {
            while (true) {
                String token = scanner.next().toUpperCase();
                char ch = token.charAt(0);
                if ((ch >= 'A' && ch <= 'D') || ch == 'X') {
                    studentResponses[i] = ch;
                    break;
                } else {
                    System.out.println("\nInvalid response! Must be A, B, C, D, or X.");
                    System.out.print("Re-enter response for question " + (i + 1) + ": ");
                }
            }
        }

        int correctAnswers = 0;
        int incorrectAnswers = 0;
        int unattempted = 0;

        // 164. Traverse both arrays using the same index.
        for (int i = 0; i < 10; i++) {
            // 165. Compare corresponding values and update counts.
            if (studentResponses[i] == 'X') {
                unattempted++;
            } else if (studentResponses[i] == answerKey[i]) {
                correctAnswers++;
            } else {
                incorrectAnswers++;
            }
        }

        // 166. Calculate score using the given marking rule and print the result.
        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correctAnswers);
        System.out.println("Incorrect Answers: " + incorrectAnswers);
        System.out.println("Unattempted: " + unattempted);

         
    }
}
