// 3. Create a program to store the digits of the number in an array and find the largest and second largest element of the array.
//
// Hint =>
// a. Create a number variable and Take user input.
// b. Define an array to store the digits. Set the size of the array to maxDigit variable initially set to 10
// c. Create an integer variable index with the value 0 to reflect the array index.
// d. Use a loop to iterate until the number is not equal to 0.
// e. Remove the last digit from the number in each iteration and add it in the array.
// f. Increment the index by 1 in each iteration and if the index count equals maxDigit then break out of the loop and the remaining digits are not added to the array
// g. Define variable to store largest and second largest digit and initialize it to zero
// h. Loop through the array and use conditional statements to find the largest and second largest number in the array
// i. Finally display the largest and second-largest number
//
// Solution note: The fixed-size array holds at most the last ten digits. The second-largest digit is treated as distinct; -1 is used to identify when none exists. Zero is counted as one digit.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class LargestDigitsFixedArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long number = input.nextLong();
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        do {
            int digit = (int) Math.abs(number % 10);
            digits[index] = digit;
            index++;
            number /= 10;

            if (index == maxDigit) {
                break;
            }
        } while (number != 0);


        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) {
            System.out.println("No distinct second-largest digit");
        } else {
            System.out.println("Second-largest digit: " + secondLargest);
        }

        input.close();
    }
}
