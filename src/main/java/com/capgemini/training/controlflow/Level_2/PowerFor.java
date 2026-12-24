// 12. Create a program to find the power of a number.
//
// Hint =>
// 1. Get integer input for two variables - number and power and check for positive integer
// 2. Create a result variable with an initial value of 1.
// 3. Run a for loop from i = 1 to i <= power. In each iteration of the loop, multiply the result by the number and assign the value to the result. Finally, print the result
//
// Solution note: Power zero gives 1. This beginner solution assumes the answer fits in a long.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PowerFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int power = input.nextInt();

        if (number > 0 && power >= 0) {
            long result = 1;

            for (long i = 1; i <= power; i++) {
                result *= number;
            }

            System.out.println("Result: " + result);
        } else {
            System.out.println("Enter a positive base and a nonnegative power.");
        }

        input.close();
    }
}
