package com.capgemini.training.programmingelement;

// 12. Write a program the find the distance in yards and miles for the distance provided by user in feets
//
// Hint => 1 mile = 1760 yards and 1 yard is 3 feet
//
// I/P => distanceInFeet
//
// O/P => Your Height in cm is ___ while in feet is ___ and inches is ___
//
// Solution note: The original output line is unrelated to this conversion; the solution prints the distance in feet, yards and miles.

import java.util.Scanner;

public class FeetConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double yards = distanceInFeet / 3;
        double miles = yards / 1760;

        System.out.println("The distance in feet is " + distanceInFeet
                + ", in yards is " + yards
                + " and in miles is " + miles);

        input.close();
    }
}
