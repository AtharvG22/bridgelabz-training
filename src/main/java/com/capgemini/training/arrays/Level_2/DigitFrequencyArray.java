// 10. Create a program to take a number as input find the frequency of each digit in the number using an array and display the frequency of each digit
//
// Hint =>
// a. Take the input for a number
// b. Find the count of digits in the number
// c. Find the digits in the number and save them in an array
// d. Find the frequency of each digit in the number. For this define a frequency array of size 10. Loop through the digits array, and increase the frequency of each digit
// e. Display the frequency of each digit in the number
//
// Solution note: All digits from 0 to 9 are displayed, including those with frequency zero; the minus sign is ignored.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class DigitFrequencyArray {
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
        int[] frequency = new int[10];
        temp = number;

        for (int i = 0; i < count; i++) {
            digits[i] = (int) Math.abs(temp % 10);
            temp /= 10;
        }

        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        for (int i = 0; i < frequency.length; i++) {
            System.out.println(i + " occurs " + frequency[i] + " time(s)");
        }

        input.close();
    }
}
