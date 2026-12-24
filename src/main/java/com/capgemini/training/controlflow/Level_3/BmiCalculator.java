// 7. Create a program to find the BMI of a person
//
// Hint =>
// a. Take user input in double for the weight (in kg) of the person and height (in cm) for the person and store it in the corresponding variable.
// b. Use the formula BMI = weight / (height * height). Note unit is kg/m^2. For this convert cm to meter
// c. Use the table to determine the weight status of the person
//
// BMI | Status
// <= 18.4 | Underweight
// 18.5 - 24.9 | Normal
// 25.0 - 39.9 | Overweight
// >= 40.0 | Obese
//
// Solution note: The code follows the provided exercise table, with continuous interval cutoffs. Its labels are assignment-specific; this is not an individualized clinical assessment.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double weight = input.nextDouble();
        double height = input.nextDouble();

        if (weight > 0 && height > 0) {
            double heightInMeters = height / 100;
            double bmi = weight / (heightInMeters * heightInMeters);

            String status;

            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal";
            } else if (bmi < 40.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            System.out.printf("BMI: %.2f%n", bmi);
            System.out.println("Status: " + status);
        } else {
            System.out.println("Enter positive weight and height.");
        }

        input.close();
    }
}
