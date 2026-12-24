// 13. Rewrite the program number 12 with the for loop instead of a while loop to find the sum of n Natural Numbers.
//
// Hint =>
// 1. Take the user input number and check whether it's a Natural number
// 2. If it's a natural number Compute using formulae as well as compute using for loop
// 3. Compare the two results and print the result

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class NaturalSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;

            for (long i = 1; i <= number; i++) {
                loopSum += i;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + loopSum);
            System.out.println("Both results are equal: " + (formulaSum == loopSum));
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}
