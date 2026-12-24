// 3. Write a program to input marks and 3 subjects physics, chemistry and maths. Compute the percentage and then calculate the grade as per the following guidelines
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
// a. Ensure the Output clearly shows the Average Mark as well as the Grade and Remarks
//
// Solution note: Marks are assumed to be out of 100. Percentage ranges are treated as continuous cutoffs.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double physics = input.nextDouble();
        double chemistry = input.nextDouble();
        double maths = input.nextDouble();

        if (physics < 0 || physics > 100 || chemistry < 0 || chemistry > 100
                || maths < 0 || maths > 100) {
            System.out.println("Enter marks between 0 and 100.");
        } else {
            double average = (physics + chemistry + maths) / 3;
            char grade;
            String remarks;

            if (average >= 80) {
                grade = 'A';
                remarks = "Level 4, above agency-normalized standards";
            } else if (average >= 70) {
                grade = 'B';
                remarks = "Level 3, at agency-normalized standards";
            } else if (average >= 60) {
                grade = 'C';
                remarks = "Level 2, below, but approaching agency-normalized standards";
            } else if (average >= 50) {
                grade = 'D';
                remarks = "Level 1, well below agency-normalized standards";
            } else if (average >= 40) {
                grade = 'E';
                remarks = "Level 1-, too below agency-normalized standards";
            } else {
                grade = 'R';
                remarks = "Remedial standards";
            }

            System.out.printf("Average mark: %.2f%%%n", average);
            System.out.println("Grade: " + grade);
            System.out.println("Remarks: " + remarks);
        }

        input.close();
    }
}
