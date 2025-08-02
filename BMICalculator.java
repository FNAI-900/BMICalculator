import java.util.*;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        System.out.println("Enter your height (cm): ");// user enter thier height in cm.

        String inputHeight = kb.next().replace(",", ".");
        double heightcm = Double.parseDouble(inputHeight);

        // Convert cm to meter.
        double height = heightcm / 100;
        System.out.println("Enter your weight (kilogram): ");// user enter thier weight in kg.
        String inputWeight = kb.next().replace(",", ".");

        double weight = Double.parseDouble(inputWeight);

        kb.nextLine();

        double bmi = weight / (height * height);// calculate the BMI

        System.out.println("Your BMI Is: " + bmi);
        System.out.println("and based on your BMI you have: ");
        // take the first character

        if (bmi >= 30) {
            System.out.println("Obese");
        } else if (bmi >= 25 && bmi <= 29.9) {
            System.out.println("Overweight");
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            System.out.println("Normal Weight");
        } else if (bmi < 18.5) {
            System.out.println("Underweight");
        }

        kb.close();

    }
}
