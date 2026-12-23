package com.capgemini.training.programmingelement;

// 10. Write a program that takes the base and height to find area of a triangle in square inches and square centimeters
//
// Hint => Area of a Triangle is ½ * base * height
//
// I/P => base, height
//
// O/P => Your Height in cm is ___ while in feet is ___ and inches is ___
//
// Solution note: The base and height are assumed to be in centimeters. The original output line is unrelated to the triangle; the solution prints both requested areas.

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in cm: ");
        double base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = input.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54);

        System.out.printf(
            "The area of the triangle is %.2f square cm "
            + "and %.2f square inches",
            areaCm, areaInches
        );

        input.close();
    }
}
