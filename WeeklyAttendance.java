package day7;

import java.util.Scanner;

public class WeeklyAttendance{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 112. Create an integer array of size 7.
        int[] attendance = new int[7];
        
        System.out.print("Attendance for 7 days: ");
        
        // 113. Use a loop to read 0 or 1 for each day.
        for (int i = 0; i < 7; i++) {
            while (true) {
                int value = scanner.nextInt();
                
                // 114. Reject any value other than 0 or 1 and ask again.
                if (value == 0 || value == 1) {
                    attendance[i] = value;
                    break; // Value is valid, proceed to the next day
                } else {
                    System.out.println("Invalid input! Please enter 1 for present or 0 for absent.");
                    System.out.print("Re-enter attendance for day " + (i + 1) + ": ");
                }
            }
        }

        // 115. Traverse the array and count present days.
        int presentDays = 0;
        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        // 116. Calculate absent days and attendance percentage.
        int absentDays = 7 - presentDays;
        double attendancePercentage = (presentDays * 100.0) / 7.0;

        // 117. Display a day-wise attendance summary and final percentage.
        System.out.println("\nWEEKLY ATTENDANCE");
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%\n", attendancePercentage);

        scanner.close();
    }
}