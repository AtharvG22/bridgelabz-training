// 10. Write a program FizzBuzz, take a number as user input and if it is a positive integer loop from 0 to the number and save the number, but for multiples of 3 save "Fizz" instead of the number, for multiples of 5 save "Buzz", and for multiples of both save "FizzBuzz". Finally, print the array results for each index position in the format Position 1 = 1, ..., Position 3 = Fizz,...
//
// Hint =>
// 1. Create a String Array to save the results and
// 2. Finally, loop again to show the results of the array based on the index position
//
// Solution note: Array indices start at 0; position values start at 1 to match the example output.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            String[] results = new String[number];

            for (int i = 0; i < results.length; i++) {
                int position = i + 1;

                if (position % 3 == 0 && position % 5 == 0) {
                    results[i] = "FizzBuzz";
                } else if (position % 3 == 0) {
                    results[i] = "Fizz";
                } else if (position % 5 == 0) {
                    results[i] = "Buzz";
                } else {
                    results[i] = String.valueOf(position);
                }
            }

            for (int i = 0; i < results.length; i++) {
                System.out.println("Position " + (i + 1) + " = " + results[i]);
            }
        } else {
            System.out.println("Enter a positive integer.");
        }

        input.close();
    }
}
