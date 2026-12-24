// 13. Rewrite the program to find all the multiples of a number below 100 using while loop.
//
// Hint =>
// 1. Get the input value for a variable named number. Check the number is a positive integer and less than 100.
// 2. Create a counter variable and assign counter = number - 1; Use a while till the counter is > 1
// 3. Inside the loop, check if the counter perfectly divides the number. If true, print the number and continue the loop.
//
// Solution note: The supplied hint describes factors, not multiples. Start at 99 and test counter % number == 0.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0 && number < 100) {
            int counter = 99;

            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Enter a positive integer less than 100.");
        }

        input.close();
    }
}
