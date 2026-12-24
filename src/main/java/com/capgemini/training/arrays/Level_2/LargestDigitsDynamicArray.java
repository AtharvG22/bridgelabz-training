// 4. Rework the program 2, especially the Hint f where if index equals maxDigit, we break from the loop. Here we want to modify to Increase the size of the array i,e maxDigit by 10 if the index is equal to maxDigit. This is done to consider all digits to find the largest and second-largest number
//
// Hint =>
// a. In Hint f inside the loop if the index is equal to maxDigit, increase maxDigit and make digits array to store more elements.
// b. To do this, we need to create a new temp array of size maxDigit, copy from the current digits array the digits into the temp array, and assign the current digits array to the temp array
// c. Now the digits array will be able to store all digits of the number in the array and then find the largest and second largest number
//
// Solution note: The reference to program 2 appears to mean program 3, which contains Hint f about maxDigit. A long input allows testing with more than ten digits; second-largest means distinct.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class LargestDigitsDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long number = input.nextLong();
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        do {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            digits[index] = (int) Math.abs(number % 10);
            index++;
            number /= 10;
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
