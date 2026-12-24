// 2. Create a program to find the bonuses of employees based on their years of service.
//
// Hint =>
// 1. Zara decided to give a bonus of 5% to employees whose year of service is more than 5 years.
// 2. Take salary and year of service in the year as input.
// 3. Print the bonus amount.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class EmployeeBonusLevel2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();
        double bonus = 0.0;

        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Bonus amount is INR " + bonus);

        input.close();
    }
}
