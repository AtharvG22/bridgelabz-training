// 15. Rewrite program 14 using for loop
//
// Hint =>
// 1. Take the integer input, check for natural number and determine the factorial using for loop and finally print the result.
//
// Solution note: 0! = 1. The limit of 20 prevents overflow of the long datatype.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number >= 0 && number <= 20) {
            long factorial = 1;

            for (int i = 1; i <= number; i++) {
                factorial *= i;
            }

            System.out.println("Factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Enter an integer from 0 to 20.");
        }

        input.close();
    }
}
