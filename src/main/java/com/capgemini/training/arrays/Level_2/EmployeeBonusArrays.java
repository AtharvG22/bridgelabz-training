// 1. Create a program to find the bonus of 10 employees based on their years of service and the total bonus amount the company Zara has to pay, along with the old and new salary.
//
// Hint =>
// a. Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or 2% if less than 5 years
// b. Define a double array to save salary and years of service for each of the 10 employees
// c. Also define a double array to save the new salary and the bonus amount as well as variables to save the total bonus, total old salary, and new salary
// d. Define a loop to take input from the user. If salary or year of service is an invalid number then ask the user to enter again. Note in this case you will have to decrement the index counter
// e. Define another loop to calculate the bonus of 10 employees based on their years of service. Save the bonus in the array, compute the new salary, and save in the array. Also, the total bonus and total old and new salary can be calculated in the loop
// f. Print the total bonus payout as well as the total old and new salary of all the employees
//
// Solution note: Enter salary and years of service for each employee. The provided rules omit exactly 5 years; this solution assigns zero bonus at exactly 5 years rather than inventing a rate.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class EmployeeBonusArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] salary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < salary.length; i++) {
            salary[i] = input.nextDouble();
            yearsOfService[i] = input.nextDouble();

            if (salary[i] < 0 || yearsOfService[i] < 0) {
                System.out.println("Invalid input. Enter salary and years of service again.");
                i--;
            }
        }

        for (int i = 0; i < salary.length; i++) {
            if (yearsOfService[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else if (yearsOfService[i] < 5) {
                bonus[i] = salary[i] * 0.02;
            } else {
                bonus[i] = 0.0;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];

            System.out.printf("Employee %d: old salary = %.2f, bonus = %.2f, new salary = %.2f%n",
                    i + 1, salary[i], bonus[i], newSalary[i]);
        }

        System.out.printf("Total bonus payout: %.2f%n", totalBonus);
        System.out.printf("Total old salary: %.2f%n", totalOldSalary);
        System.out.printf("Total new salary: %.2f%n", totalNewSalary);

        input.close();
    }
}
