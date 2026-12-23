package com.capgemini.training.programmingelement;

// 10. Create a program to divide N number of chocolates among M children.
//
// Hint =>
// 1. Get an integer value from user for the numberOfchocolates and numberOfChildren.
// 2. Find the number of chocolates each child gets and number of remaining chocolates
// 3. Display the results
//
// I/P => numberOfchocolates, numberOfChildren
//
// O/P => The number of chocolates each child gets is ___ and the number of remaining chocolates are ___

import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();

        // Assume numberOfChildren is positive.
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("The number of chocolates each child gets is "
                + chocolatesPerChild + " and the number of remaining chocolates are "
                + remainingChocolates);

        input.close();
    }
}
