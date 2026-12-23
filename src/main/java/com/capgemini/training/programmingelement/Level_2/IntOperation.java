package com.capgemini.training.programmingelement;

// 2. Write an IntOperation program by taking a, b, and c as input values and print the following integer operations a + b *c, a * b + c, c + a / b, and a % b + c. Please also understand the precedence of the operators.
//
// Hint =>
// 1. Create variables a, b, c of int data type.
// 2. Take user input for a, b, and c.
// 3. Compute 3 integer operations and assign result to a variable
// 4. Finally print the result and try to understand operator precedence.
//
// I/P => fee, discountPrecent
//
// O/P => The results of Int Operations are —-, -—, and —-
//
// Solution note: The question lists four operations, so the program takes a, b and c and prints all four results. Multiplication, division and modulus have higher precedence than addition.

import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        // Assume b is nonzero.
        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;

        System.out.println("The results of Int Operations are "
                + result1 + ", " + result2 + ", "
                + result3 + ", and " + result4);

        input.close();
    }
}
