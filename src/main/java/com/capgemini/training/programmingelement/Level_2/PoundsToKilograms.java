package com.capgemini.training.programmingelement;

// 12. Create a program to convert weight in pounds to kilograms.
//
// Hint => 1 pound = 2.2 kg
//
// I/P => weight
//
// O/P => The weight of the person in pound is ___ and in kg is ___
//
// Solution note: The conversion in the hint is reversed. Approximately 1 kg = 2.2 pounds, so divide pounds by 2.2 to find kilograms.

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double weight = input.nextDouble();

        double weightInKg = weight / 2.2;

        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + weightInKg);

        input.close();
    }
}
