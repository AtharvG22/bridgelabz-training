package com.capgemini.training.programmingelement;

// 9. An athlete runs in a triangular park with sides provided as input by the user in meters. If the athlete wants to complete a 5 km run, then how many rounds must the athlete complete
//
// Hint => The perimeter of a triangle is the addition of all sides and rounds is distance/perimeter
//
// I/P => side1, side2, side3
//
// O/P => The total number of rounds the athlete will run is ___ to complete 5 km
//
// Note: The solution assumes valid positive triangle sides and allows partial rounds to reach exactly 5 km. If only full rounds are allowed, use Math.ceil(rounds) for the minimum number needed to cover at least 5 km.

import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;

        double rounds = 5000.0 / perimeter;

        System.out.println("The total number of rounds the athlete will run is "
                + rounds + " to complete 5 km");

        input.close();
    }
}
