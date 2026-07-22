package day1;

import java.util.Scanner;
public class LabReadinessChecker {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("JAVA LAB READINESS CHECK");
		System.out.print("Student name:");
		String studentname=sc.nextLine();
		System.out.print("Laboratory: ");
		String labname=sc.nextLine();
		System.out.println("Status:Java environment is ready.");
        System.out.println("Compile: javac LabReadinessChecker.java");
        System.out.println("Run: java LabReadinessChecker");
	}
}


    


