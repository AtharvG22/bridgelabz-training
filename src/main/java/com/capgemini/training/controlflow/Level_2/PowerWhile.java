// 14. Rewrite the above program to find the power of a number using a while loop.
//
// Hint =>
// 1. Get integer input for two variables named number and power.
// 2. Create a result variable with an initial value of 1.
// 4. Create a temp variable counter and initialize to zero. Use the while loop till counter == power.
// 3. In each iteration of the loop, multiply the result by the number and assign the value to the result. Also, increment the counter.
// 4. Finally, print the result
//
// Solution note: Use counter < power to execute the loop exactly power times. The result is assumed to fit in a long.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int power = input.nextInt();

        if (number > 0 && power >= 0) {
            long result = 1;
            int counter = 0;

            while (counter < power) {
                result *= number;
                counter++;
            }

            System.out.println("Result: " + result);
        } else {
            System.out.println("Enter a positive base and a nonnegative power.");
        }

        input.close();
    }
}
