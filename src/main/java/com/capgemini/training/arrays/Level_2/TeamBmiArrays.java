// 6. An organization took up an exercise to find the Body Mass Index (BMI) of all the persons in the team. For this create a program to find the BMI and display the height, weight, BMI and status of each individual
//
// Hint =>
// a. Take input for a number of persons
// b. Create arrays to store the weight, height, BMI, and weight status of the persons
// c. Take input for the weight and height of the persons
// d. Calculate the BMI of all the persons and store them in an array and also find the weight status of the persons
// e. Display the height, weight, BMI, and weight status of each person
// f. Use the table to determine the weight status of the person
//
// BMI | Status
// <= 18.4 | Underweight
// 18.5 - 24.9 | Normal
// 25.0 - 39.9 | Overweight
// >= 40.0 | Obese
//
// Solution note: Enter weight in kg and height in cm. The exercise-specific table is reproduced with continuous cutoffs; its labels are not an individualized clinical assessment.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class TeamBmiArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            double[] weight = new double[number];
            double[] height = new double[number];
            double[] bmi = new double[number];
            String[] weightStatus = new String[number];

            for (int i = 0; i < number; i++) {
                weight[i] = input.nextDouble();
                height[i] = input.nextDouble();

                if (weight[i] <= 0 || height[i] <= 0) {
                    System.out.println("Enter positive weight and height again.");
                    i--;
                }
            }

            for (int i = 0; i < number; i++) {
                double heightInMeters = height[i] / 100.0;
                bmi[i] = weight[i] / (heightInMeters * heightInMeters);

                if (bmi[i] < 18.5) {
                    weightStatus[i] = "Underweight";
                } else if (bmi[i] < 25.0) {
                    weightStatus[i] = "Normal";
                } else if (bmi[i] < 40.0) {
                    weightStatus[i] = "Overweight";
                } else {
                    weightStatus[i] = "Obese";
                }

            }

            for (int i = 0; i < number; i++) {
                System.out.printf("Person %d: height = %.2f cm, weight = %.2f kg, BMI = %.2f, status = %s%n",
                        i + 1, height[i], weight[i], bmi[i], weightStatus[i]);
            }
        } else {
            System.out.println("Enter a positive number of persons.");
        }

        input.close();
    }
}
