// 11. Rewrite the program 10 to find the sum until the user enters 0 or a negative number using while loop and break statement
//
// Hint =>
// 1. Use infinite while loop as in while (true)
// 2. Take the user entry and check if the user entered 0 or a negative number to break the loop using break;

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class SumUntilNonPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        while (true) {
            double number = input.nextDouble();

            if (number <= 0) {
                break;
            }

            total += number;
        }

        System.out.println("The total is " + total);

        input.close();
    }
}
