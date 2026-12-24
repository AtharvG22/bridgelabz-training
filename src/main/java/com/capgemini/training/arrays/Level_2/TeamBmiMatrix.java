// 7. Rewrite the above program using multi-dimensional array to store height, weight, and BMI in 2D array for all the persons
//
// Hint =>
// a. Take input for a number of persons
// b. Create a multi-dimensional array to store weight, height and BMI. Also create an array to store the weight status of the persons
//    double[][] personData = new double[number][3];
//    String[] weightStatus = new String[number];
// c. Take input for weight and height of the persons and for negative values ask the user to enter positive values
// d. Calculate BMI of all the persons and store them in the personData array and also find the weight status and put them in the weightStatus array
// e. Display the height, weight, BMI and status of each person
//
// Solution note: The columns are 0 = weight in kg, 1 = height in cm, 2 = BMI. This uses the same assignment table as Question 6.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class TeamBmiMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            double[][] personData = new double[number][3];
            String[] weightStatus = new String[number];

            for (int i = 0; i < number; i++) {
                personData[i][0] = input.nextDouble();
                personData[i][1] = input.nextDouble();

                if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                    System.out.println("Enter positive weight and height again.");
                    i--;
                }
            }

            for (int i = 0; i < number; i++) {
                double heightInMeters = personData[i][1] / 100.0;
                personData[i][2] = personData[i][0] / (heightInMeters * heightInMeters);

                if (personData[i][2] < 18.5) {
                    weightStatus[i] = "Underweight";
                } else if (personData[i][2] < 25.0) {
                    weightStatus[i] = "Normal";
                } else if (personData[i][2] < 40.0) {
                    weightStatus[i] = "Overweight";
                } else {
                    weightStatus[i] = "Obese";
                }

            }

            for (int i = 0; i < number; i++) {
                System.out.printf("Person %d: height = %.2f cm, weight = %.2f kg, BMI = %.2f, status = %s%n",
                        i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
            }
        } else {
            System.out.println("Enter a positive number of persons.");
        }

        input.close();
    }
}
