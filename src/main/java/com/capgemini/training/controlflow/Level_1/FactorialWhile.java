// 14. Write a Program to find the factorial of an integer entered by the user.
//
// Hint =>
// 1. For example, the factorial of 4 is 1 * 2 * 3 * 4 which is 24.
// 2. Take an integer input from the user and assign it to the variable. Check the user has entered a positive integer.
// 3. Using a while loop, compute the factorial.
// 4. Print the factorial at the end.
//
// Solution note: 0! = 1. The limit of 20 prevents overflow of the long datatype.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number >= 0 && number <= 20) {
            long factorial = 1;
            int i = 1;

            while (i <= number) {
                factorial *= i;
                i++;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Enter an integer from 0 to 20.");
        }

        input.close();
    }
}
