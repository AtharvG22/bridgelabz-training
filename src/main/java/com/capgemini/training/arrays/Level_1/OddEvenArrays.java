// 7. Create a program to save odd and even numbers into odd and even arrays between 1 to the number entered by the user. Finally, print the odd and even numbers array
//
// Hint =>
// 1. Get an integer input from the user, assign it to a variable number, and check for Natural Number. If not a natural number then print an error and exit the program
// 2. Create an integer array for even and odd numbers with size = number / 2 + 1
// 3. Create index variables for odd and even numbers and initialize them to zero
// 4. Using a for loop, iterate from 1 to the number, and in each iteration of the loop, save the odd or even number into the corresponding array
// 5. Finally, print the odd and even numbers array using the odd and even index

package com.capgemini.training.arrays;

import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();

        if (number > 0) {
            int size = number / 2 + 1;
            int[] oddNumbers = new int[size];
            int[] evenNumbers = new int[size];
            int oddIndex = 0;
            int evenIndex = 0;

            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    evenNumbers[evenIndex] = i;
                    evenIndex++;
                } else {
                    oddNumbers[oddIndex] = i;
                    oddIndex++;
                }
            }

            System.out.println("Odd numbers:");
            for (int i = 0; i < oddIndex; i++) {
                System.out.print(oddNumbers[i] + " ");
            }

            System.out.println();
            System.out.println("Even numbers:");
            for (int i = 0; i < evenIndex; i++) {
                System.out.print(evenNumbers[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}
