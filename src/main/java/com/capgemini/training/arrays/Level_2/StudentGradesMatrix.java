// 9. Rewrite the above program to store the marks of the students in physics, chemistry and maths in a 2D array and then compute the percentage and grade
//
// Hint =>
// a. All the steps are the same as the problem 8 except the marks are stored in a 2D array
// b. Use the 2D array to calculate the percentages, and grades of the students
//
// Solution note: The three columns represent Physics, Chemistry and Maths; the grading table is the same as Question 8.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class StudentGradesMatrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            double[][] marks = new double[number][3];
            double[] percentages = new double[number];
            char[] grades = new char[number];
            String[] remarks = new String[number];

            for (int i = 0; i < number; i++) {
                boolean valid = true;
                for (int j = 0; j < 3; j++) {
                    marks[i][j] = input.nextDouble();

                    if (marks[i][j] < 0 || marks[i][j] > 100) {
                        valid = false;
                    }
                }

                if (!valid) {
                    System.out.println("Enter marks between 0 and 100 again.");
                    i--;
                }
            }

            for (int i = 0; i < number; i++) {
                double sum = 0.0;
                for (int j = 0; j < 3; j++) {
                    sum += marks[i][j];
                }

                percentages[i] = sum / 3.0;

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
                        i + 1, marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i]);
                System.out.println("Remarks: " + remarks[i]);
            }
        } else {
            System.out.println("Enter a positive number of students.");
        }

        input.close();
    }
}
