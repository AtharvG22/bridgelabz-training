// 6. Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights
//
// Hint =>
// 1. Take user input for the age and height of the 3 friends and store it in a variable
// 2. Find the smallest of the 3 ages to find the youngest friend and display it
// 3. Find the largest of the 3 heights to find the tallest friend and display it
//
// Solution note: Enter each friend’s age followed by height, in the order Amar, Akbar, Anthony. Ties are displayed rather than arbitrarily discarded.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class YoungestAndTallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();

        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest: Amar");
        }
        if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest: Akbar");
        }
        if (anthonyAge <= amarAge && anthonyAge <= akbarAge) {
            System.out.println("Youngest: Anthony");
        }

        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest: Amar");
        }
        if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest: Akbar");
        }
        if (anthonyHeight >= amarHeight && anthonyHeight >= akbarHeight) {
            System.out.println("Tallest: Anthony");
        }

        input.close();
    }
}
