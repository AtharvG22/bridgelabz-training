// 5. Create a program to find the multiplication table of a number entered by the user from 6 to 9 and display the result
//
// Hint =>
// 1. Take integer input and store it in the variable number as well as define an integer array to store the multiplication result in the variable multiplicationResult
// 2. Using a for loop, find the multiplication table of numbers from 6 to 9 and save the result in the array
// 3. Finally, display the result from the array in the format number * i = ___
//
// Solution note: Products are assumed to fit in int.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int[] multiplicationResult = new int[4];

        for (int i = 6; i <= 9; i++) {
            multiplicationResult[i - 6] = number * i;
        }

        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 6) + " = " + multiplicationResult[i]);
        }

        input.close();
    }
}
