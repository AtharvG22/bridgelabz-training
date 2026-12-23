package com.capgemini.training.programmingelement;

// 3. Create a program to convert the distance of 10.8 kilometers to miles.
//
// Hint: 1 km = 1.6 miles
//
// I/P => NONE
//
// O/P => The distance ___ km in miles is ___
//
// Solution note: The original hint reverses the conversion. The solution uses the approximate relation 1 mile = 1.6 km, consistent with question 8.

public class KilometersToMiles {
    public static void main(String[] args) {
        double km = 10.8;
        // Approximate conversion: 1 mile = 1.6 km.
        double miles = km / 1.6;

        System.out.println("The distance " + km
                + " km in miles is " + miles);
    }
}
