// 11. Create a program to find all the multiples of a number taken as user input below 100.
//
// Hint =>
// 1. Get the input value for a variable named number. Check the number is a positive integer and less than 100.
// 2. Run a for loop backward: from i = 100 to i = 1.
// 3. Inside the loop, check if i perfectly divide the number. If true, print the number and continue the loop.
//
// Solution note: Multiples below 100 are tested with i % number == 0, starting at 99 to exclude 100.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class MultiplesBelow100For {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0 && number < 100) {
            for (int i = 99; i >= 1; i--) {
                if (i % number == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        } else {
            System.out.println("Enter a positive integer less than 100.");
        }

        input.close();
    }
}
