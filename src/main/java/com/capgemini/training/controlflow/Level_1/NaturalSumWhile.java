// 12. Write a program to find the sum of n natural numbers using while loop compare the result with the formulae n*(n+1)/2 and show the result from both computations was correct.
//
// Hint =>
// 1. Take the user input number and check whether it's a Natural number
// 2. If it's a natural number Compute using formulae as well as compute using while loop
// 3. Compare the two results and print the result

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            long formulaSum = (long) number * (number + 1L) / 2;
            long loopSum = 0;
            long i = 1;

            while (i <= number) {
                loopSum += i;
                i++;
            }

            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + loopSum);
            System.out.println("Both results are equal: " + (formulaSum == loopSum));
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}
