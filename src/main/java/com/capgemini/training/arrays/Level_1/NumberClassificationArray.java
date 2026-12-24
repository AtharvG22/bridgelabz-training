// 2. Write a program to take user input for 5 numbers and check whether a number is positive, negative, or zero. Further for positive numbers check if the number is even or odd. Finally compare the first and last elements of the array and display if they equal, greater or less
//
// Hint =>
// 1. Define an integer array of 5 elements and get user input to store in the array.
// 2. Loop through the array using the length If the number is positive, check for even or odd numbers and print accordingly
// 3. If the number is negative, print negative. Else if the number is zero, print zero.
// 4. Finally compare the first and last element of the array and display if they equal, greater or less

package com.capgemini.training.arrays;

import java.util.Scanner;

public class NumberClassificationArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[5];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];

            if (number > 0) {
                if (number % 2 == 0) {
                    System.out.println(number + " is positive and even.");
                } else {
                    System.out.println(number + " is positive and odd.");
                }
            } else if (number < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println(number + " is zero.");
            }
        }

        int first = numbers[0];
        int last = numbers[numbers.length - 1];

        if (first == last) {
            System.out.println("The first and last elements are equal.");
        } else if (first > last) {
            System.out.println("The first element is greater than the last element.");
        } else {
            System.out.println("The first element is less than the last element.");
        }

        input.close();
    }
}
