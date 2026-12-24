// 9. Working with Multi-Dimensional Arrays. Write a Java program to create a 2D Array and Copy the 2D Array into a single dimension array
//
// Hint =>
// 1. Take user input for rows and columns, create a 2D array (Matrix), and take the user input
// 2. Copy the elements of the matrix to a 1D array. For this create a 1D array of size rows*columns as in int[] array = new int[rows * columns];
// 3. Define the index variable and Loop through the 2D array. Copy every element of the 2D array into the 1D array and increment the index
// 4. Note: For looping through the 2D array, you will need Nested for loop, Outer for loop for rows, and the inner for loops to access each element

package com.capgemini.training.arrays;

import java.util.Scanner;

public class MatrixToArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int rows = input.nextInt();
        int columns = input.nextInt();

        if (rows > 0 && columns > 0) {
            int[][] matrix = new int[rows][columns];
            int[] array = new int[rows * columns];
            int index = 0;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    matrix[i][j] = input.nextInt();
                }
            }

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    array[index] = matrix[i][j];
                    index++;
                }
            }

            System.out.println("1D array:");
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Enter positive dimensions.");
        }

        input.close();
    }
}
