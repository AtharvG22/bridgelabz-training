// 7. Create a program to find the factors of a number taken as user input.
//
// Hint =>
// 1. Get the input value for a variable named number and check if it is a positive integer.
// 2. Run a for loop from i = 1 to i < number. In each iteration of the loop, check if the number is perfectly divisible by i. If true, print the value of i.
//
// Solution note: The hint requests proper factors (excluding the number itself). To include the number, change the condition to i <= number.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class FactorsFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Enter a positive integer.");
        }

        input.close();
    }
}
