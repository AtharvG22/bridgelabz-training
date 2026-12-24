// 2. Rewrite program 1 to determine Leap Year with single if condition using logical and && and or || operators
//
// Solution note: The Gregorian-calendar input check is separate from the combined leap-year condition.

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int year = input.nextInt();

        if (year < 1582) {
            System.out.println("Enter a year greater than or equal to 1582.");
        } else if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}
