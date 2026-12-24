// 5. Create a program to take a number as input and reverse the number. To do this, store the digits of the number in an array and display the array in reverse order
//
// Hint =>
// a. Take user input for a number.
// b. Find the count of digits in the number.
// c. Find the digits in the number and save them in an array
// d. Create an array to store the elements of the digits array in reverse order
// e. Finally, display the elements of the array in reverse order
//
// Solution note: Printing the reversed digit array preserves zeros, so 1200 becomes 0021.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class ReverseDigitsArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long number = input.nextLong();
        long temp = number;
        int count = 0;

        do {
            count++;
            temp /= 10;
        } while (temp != 0);

        int[] digits = new int[count];
        int[] reversed = new int[count];
        temp = number;

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int) Math.abs(temp % 10);
            temp /= 10;
        }

        for (int i = 0; i < count; i++) {
            reversed[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed number: ");
        if (number < 0) {
            System.out.print("-");
        }

        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i]);
        }
        System.out.println();

        input.close();
    }
}
