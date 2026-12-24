// 4. Write a Program to check if the given number is a prime number or not
//
// Hint =>
// a. A number that can be divided exactly only by itself and 1 are Prime Numbers
// b. Prime Numbers checks are done for numbers greater than 1
// c. Loop through all the numbers from 2 to the user input number and check if the reminder is zero. If the reminder is zero break out from the loop as the number is divisible by some other number and is not a prime number.
// d. Use the isPrime boolean variable to store the result

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        boolean isPrime = number > 1;

        if (isPrime) {
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        input.close();
    }
}
