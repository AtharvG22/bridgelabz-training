// 7. Write a program SpringSeason that takes two int values month and day from the command line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”.
//
// Hint =>
// 1. Spring Season is from March 20 to June 20
//
// Solution note: Run with two command-line arguments, for example: java SpringSeason.java 3 20.

package com.capgemini.training.controlflow;

public class SpringSeason {
    public static void main(String[] args) {
        if (args.length == 2) {
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);

            if ((month == 3 && day >= 20 && day <= 31)
                    || (month == 4 && day >= 1 && day <= 30)
                    || (month == 5 && day >= 1 && day <= 31)
                    || (month == 6 && day >= 1 && day <= 20)) {
                System.out.println("Its a Spring Season");
            } else {
                System.out.println("Not a Spring Season");
            }
        } else {
            System.out.println("Enter month and day as command-line arguments.");
        }
    }
}
