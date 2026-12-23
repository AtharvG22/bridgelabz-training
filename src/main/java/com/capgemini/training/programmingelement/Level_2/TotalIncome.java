package com.capgemini.training.programmingelement;

// 6. Create a program to find the total income of a person by taking salary and bonus from user
//
// Hint =>
// 1. Create a variable named salary and take user input.
// 2. Create another variable bonus and take user input.
// 3. Compute income by adding salary and bonus and print the result
//
// I/P => salary, bonus
//
// O/P => The salary is INR ___ and bonus is INR ___. Hence Total Income is INR ___

import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double salary = input.nextDouble();
        double bonus = input.nextDouble();

        double income = salary + bonus;

        System.out.println("The salary is INR " + salary
                + " and bonus is INR " + bonus
                + ". Hence Total Income is INR " + income);

        input.close();
    }
}
