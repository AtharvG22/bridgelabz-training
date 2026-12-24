// 10. Write a program to create a calculator using switch...case.
//
// Hint =>
// a. Create two double variables named first and second and a String variable named op.
// b. Get input values for all variables.
// c. The input for the operator can only be one of the four values: "+", "-", "*" or "/".
// d. Run a for loop from i = 1 to i < number.
// e. Based on the input value of the op, perform specific operations using the switch...case statement and print the result.
// f. If op is +, perform addition between first and second; if it is -, perform subtraction and so on.
// g. If op is neither of those 4 values, print Invalid Operator.
//
// Solution note: The unrelated for-loop hint is not needed for a calculator. Enter the two numbers followed by the operator.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();

        switch (op) {
            case "+":
                System.out.println(first + second);
                break;
            case "-":
                System.out.println(first - second);
                break;
            case "*":
                System.out.println(first * second);
                break;
            case "/":
                if (second != 0) {
                    System.out.println(first / second);
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;
            default:
                System.out.println("Invalid Operator");
        }

        input.close();
    }
}
