package com.capgemini.training.programmingelement;

// 3. Similarly, write the DoubleOpt program by taking double values and doing the same operations.

import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        // Assume b is nonzero.
        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;

        System.out.println("The results of Double Operations are "
                + result1 + ", " + result2 + ", "
                + result3 + ", and " + result4);

        input.close();
    }
}
