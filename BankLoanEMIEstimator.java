package day5;

import java.util.Scanner;

public class BankLoanEMIEstimator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Annual interest rate: ");
        double rate = scanner.nextDouble();

        System.out.print("Loan period in years: ");
        double years = scanner.nextDouble();

        System.out.print("Number of months: ");
        int months = scanner.nextInt();

        
        if (principal <= 0 || rate < 0 || years <= 0 || months <= 0) {
            System.out.println("Error: Input values must be positive and greater than zero.");
            scanner.close();
            return;
        }

       
        double interest = calculateInterest(principal, rate, years);
        double totalPayable = calculateTotalPayable(principal, interest);
        double monthlyInstallment = calculateMonthlyInstallment(totalPayable, months);

        
        System.out.println("\nLOAN ESTIMATE");
        System.out.printf("Simple Interest: Rs. %.2f\n", interest);
        System.out.printf("Total Payable: Rs. %.2f\n", totalPayable);
        System.out.printf("Monthly Instalment: Rs. %.2f\n", monthlyInstallment);

        scanner.close();
    }

    
    public static double calculateInterest(double principal, double rate, double years) {
        return (principal * rate * years) / 100.0;
    }

    
    public static double calculateTotalPayable(double principal, double interest) {
        return principal + interest;
    }

   
    public static double calculateMonthlyInstallment(double totalPayable, int months) {
        return totalPayable / months;
    }
}