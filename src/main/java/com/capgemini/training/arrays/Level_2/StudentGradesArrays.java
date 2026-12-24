// 8. Create a program to input marks of students in 3 subjects physics, chemistry, and maths. Compute the percentage and then calculate the grade as per the following guidelines
//
// Grade | Remarks | Marks
// A | (Level 4, above agency-normalized standards) | 80% and above
// B | (Level 3, at agency-normalized standards) | 70-79%
// C | (Level 2, below, but approaching agency-normalized standards) | 60-69%
// D | (Level 1, well below agency-normalized standards) | 50-59%
// E | (Level 1-, too below agency-normalized standards) | 40-49%
// R | (Remedial standards) | 39% and below
//
// Hint =>
// a. Take input for the number of students
// b. Create arrays to store marks, percentages, and grades of the students
// c. Take input for marks of students in physics, chemistry, and maths. If the marks are negative, ask the user to enter positive values and decrement the index
// d. Calculate the percentage and grade of the students based on the percentage
// e. Display the marks, percentages, and grades of each student
//
// Solution note: Marks are assumed to be out of 100 for each subject. Grades follow continuous percentage cutoffs.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class StudentGradesArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            double[] physics = new double[number];
            double[] chemistry = new double[number];
            double[] maths = new double[number];
            double[] percentages = new double[number];
            char[] grades = new char[number];
            String[] remarks = new String[number];

            for (int i = 0; i < number; i++) {
                physics[i] = input.nextDouble();
                chemistry[i] = input.nextDouble();
                maths[i] = input.nextDouble();

                if (physics[i] < 0 || physics[i] > 100
                        || chemistry[i] < 0 || chemistry[i] > 100
                        || maths[i] < 0 || maths[i] > 100) {
                    System.out.println("Enter marks between 0 and 100 again.");
                    i--;
                }
            }

            for (int i = 0; i < number; i++) {
                percentages[i] = (physics[i] + chemistry[i] + maths[i]) / 3.0;

                if (percentages[i] >= 80) {
                    grades[i] = 'A';
                    remarks[i] = "Level 4, above agency-normalized standards";
                } else if (percentages[i] >= 70) {
                    grades[i] = 'B';
                    remarks[i] = "Level 3, at agency-normalized standards";
                } else if (percentages[i] >= 60) {
                    grades[i] = 'C';
                    remarks[i] = "Level 2, below, but approaching agency-normalized standards";
                } else if (percentages[i] >= 50) {
                    grades[i] = 'D';
                    remarks[i] = "Level 1, well below agency-normalized standards";
                } else if (percentages[i] >= 40) {
                    grades[i] = 'E';
                    remarks[i] = "Level 1-, too below agency-normalized standards";
                } else {
                    grades[i] = 'R';
                    remarks[i] = "Remedial standards";
                }

            }

            for (int i = 0; i < number; i++) {
                System.out.printf("Student %d: Physics = %.2f, Chemistry = %.2f, Maths = %.2f, Percentage = %.2f%%, Grade = %c%n",
                        i + 1, physics[i], chemistry[i], maths[i], percentages[i], grades[i]);
                System.out.println("Remarks: " + remarks[i]);
            }
        } else {
            System.out.println("Enter a positive number of students.");
        }

        input.close();
    }
}
