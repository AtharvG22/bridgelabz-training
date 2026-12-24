// 2. Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights
//
// Hint =>
// a. Take user input for age and height for the 3 friends and store it in two arrays each to store the values for age and height of the 3 friends
// b. Loop through the array and find the youngest of the 3 friends and the tallest of the 3 friends
// c. Finally display the youngest and tallest of the 3 friends
//
// Solution note: Enter age and height in pairs, in the order Amar, Akbar, Anthony. Tied friends are all displayed.

package com.capgemini.training.arrays;

import java.util.Scanner;

public class YoungestTallestArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        for (int i = 0; i < names.length; i++) {
            ages[i] = input.nextInt();
            heights[i] = input.nextDouble();
        }

        int youngestAge = ages[0];
        double tallestHeight = heights[0];

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < youngestAge) {
                youngestAge = ages[i];
            }

            if (heights[i] > tallestHeight) {
                tallestHeight = heights[i];
            }
        }

        for (int i = 0; i < names.length; i++) {
            if (ages[i] == youngestAge) {
                System.out.println("Youngest: " + names[i]);
            }
            if (heights[i] == tallestHeight) {
                System.out.println("Tallest: " + names[i]);
            }
        }

        input.close();
    }
}
