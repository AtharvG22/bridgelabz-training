package com.capgemini.training.programmingelement;

// 8. Rewrite the Sample Program 2 with user inputs
//
// Hint =>
// 1. Create variables and take user inputs for name, fromCity, viaCity, toCity
// 2. Create variables and take user inputs for distances fromToVia and viaToFinalCity in Miles
// 3. Create Variables and take time taken
// 4. Finally, print the result and try to understand operator precedence.
//
// I/P => fee, discountPrecent
//
// O/P => The results of Int Operations are ___, ___, and ___
//
// Solution note: Sample Program 2 was not provided, and the original I/P and O/P lines are unrelated to the travel details. This solution follows the hints, assuming the travel time is entered in hours for each leg, and calculates total distance and total travel time.

import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name = input.nextLine();
        String fromCity = input.nextLine();
        String viaCity = input.nextLine();
        String toCity = input.nextLine();

        double fromToVia = input.nextDouble();
        double viaToFinalCity = input.nextDouble();

        double timeFromToVia = input.nextDouble();
        double timeViaToFinalCity = input.nextDouble();

        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println(name + " travelled from " + fromCity
                + " to " + toCity + " via " + viaCity
                + ". The total distance is " + totalDistance
                + " miles and the total time taken is "
                + totalTime + " hours.");

        input.close();
    }
}
