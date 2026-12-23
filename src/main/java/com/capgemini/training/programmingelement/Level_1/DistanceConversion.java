package com.capgemini.training.programmingelement;

// 8. Create a program to convert distance in kilometers to miles.
//
// Hint =>
// 1. Create a variable km and assign type as double as in double km;
// 2. Create Scanner Object to take user input from Standard Input that is the Keyboard as in Scanner input = new Scanner(System.in);
// 3. Use Scanner Object to take user input for km as in km = input.nextInt();
// 4. Use 1 mile = 1.6 km formulae to calculate miles and show the output
//
// I/P => km
//
// O/P => The total miles is ___ mile for the given ___ km
//
// Solution note: nextDouble() is used instead of nextInt() to accept decimal distances.

import java.util.Scanner;

public class DistanceConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        double miles = km / 1.6;

        System.out.println("The total miles is " + miles
                + " mile for the given " + km + " km");

        input.close();
    }
}
