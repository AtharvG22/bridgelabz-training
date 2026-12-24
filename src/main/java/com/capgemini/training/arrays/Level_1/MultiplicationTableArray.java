// 3. Create a program to print a multiplication table of a number.
//
// Hint =>
// 1. Get an integer input and store it in the number variable. Also, define a integer array to store the results of multiplication from 1 to 1
// 2. Run a loop from 1 to 10 and store the results in the multiplication table array
// 3. Finally, display the result from the array in the format number * i = ___
//
// Solution note: The first hint says 1 to 1; the second clarifies that the range is 1 to 10. Products are assumed to fit in int.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class MultiplicationTableArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int[] multiplicationTable = new int[10];

        for (int i = 1; i <= 10; i++) {
            multiplicationTable[i - 1] = number * i;
        }

        for (int i = 0; i < multiplicationTable.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + multiplicationTable[i]);
        }

        input.close();
    }
}
