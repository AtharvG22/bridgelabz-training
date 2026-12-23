package com.capgemini.training.programmingelement;

// 11. Write a program to find the side of the square whose parameter you read from user
//
// Hint => Perimeter of Square is 4 times side
//
// I/P => perimeter
//
// O/P => The length of the side is ___ whose perimeter is ____
//
// Solution note: The question's word 'parameter' is interpreted as 'perimeter'.

import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        double side = perimeter / 4;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}
