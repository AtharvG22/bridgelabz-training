package com.capgemini.training.programmingelement;

// 11. Write a program to create a basic calculator that can perform addition, subtraction, multiplication, and division. The program should ask for two numbers (floating point) and perform all the operations
//
// Hint =>
// 1. Create a variable number1 and number 2 and take user inputs.
// 2. Perform Arithmetic Operations of addition, subtraction, multiplication and division and assign the result to a variable and finally print the result
//
// I/P => number1, number2
//
// O/P => The addition, subtraction, multiplication and division value of 2 numbers ___ and ___ is ___, ___, ___, and ___

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        // Assume the second number is nonzero.
        double division = number1 / number2;

        System.out.println(
            "The addition, subtraction, multiplication and division "
            + "value of 2 numbers " + number1 + " and " + number2
            + " is " + addition + ", " + subtraction + ", "
            + multiplication + ", and " + division
        );

        input.close();
    }
}
