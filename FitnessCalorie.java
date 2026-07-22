package day5;

import java.util.Scanner;

public class FitnessCalorie {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Weight in kg: ");
        double weight = scanner.nextDouble();

        System.out.print("Height in metres: ");
        double height = scanner.nextDouble();

        if (weight <= 0 || height <= 0) {
            System.out.println("Error: Weight and height must be positive values.");
            scanner.close();
            return;
        }

        double bmi = calculateBMI(weight, height);

        String category = getBMICategory(bmi);
        
        String recommendation;
        if (category.equals("Underweight")) {
            recommendation = "Increase caloric intake and focus on nutrient-dense foods.";
        } else if (category.equals("Normal")) {
            recommendation = "Maintain regular exercise and balanced diet.";
        } else if (category.equals("Overweight")) {
            recommendation = "Incorporate regular cardio sessions and watch portion sizes.";
        } else {
            recommendation = "Consult a health professional for a structured plan.";
        }

        System.out.println("\nFITNESS REPORT");
        System.out.printf("BMI: %.2f\n", bmi);
        System.out.println("Category: " + category);
        System.out.println("Recommendation: " + recommendation);

        scanner.close();
    }

    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi >= 18.5 && bmi < 25.0) {
            return "Normal";
        } else if (bmi >= 25.0 && bmi < 30.0) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
