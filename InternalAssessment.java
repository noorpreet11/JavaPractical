package day9;

import java.util.Scanner;

public class InternalAssessment{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 149. Create a 5 x 3 integer array.
        int[][] marks = new int[5][3];

        System.out.println("Marks for 5 students, 3 assessments each:");

       
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 3; j++) {
                while (true) {
                    int inputMark = scanner.nextInt();
                    
                   
                    if (inputMark >= 0 && inputMark <= 100) {
                        marks[i][j] = inputMark;
                        break;
                    } else {
                        System.out.println("Invalid entry. Marks must be between 0 and 100.");
                        System.out.print("Re-enter mark for Student " + (i + 1) + ", Assessment " + (j + 1) + ": ");
                    }
                }
            }
        }

        System.out.println(); 

      
        for (int i = 0; i < 5; i++) {
           
            int total = 0;

            // 152. Use the inner loop to add all three marks.
            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            // 153. Calculate the student average after the inner loop.
            double average = total / 3.0;

            // 154. Print a student-wise result summary.
            System.out.printf("Student %d: Total %d, Average %.2f\n", (i + 1), total, average);
        }

        scanner.close();
    }
}