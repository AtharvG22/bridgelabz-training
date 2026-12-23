package com.capgemini.training.programmingelement;

// 4. Write a TemperaturConversion program, given the temperature in Celsius as input outputs the temperature in Fahrenheit
//
// Hint =>
// 1. Create a celsius variable and take the temperature as user input
// 2. Use the Formulae Celsius to Fahrenheit: (°C × 9/5) + 32 = °F and assign to farenheitResult and print the result
//
// I/P => celcius
//
// O/P => The ____ celsius is _____ fahrenheit

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius = input.nextDouble();

        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        System.out.println("The " + celsius + " celsius is "
                + fahrenheitResult + " fahrenheit");

        input.close();
    }
}
