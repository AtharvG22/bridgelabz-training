package com.capgemini.training.programmingelement;

// 4. Create a program to calculate the profit and loss in number and percentage based on the cost price of INR 129 and the selling price of INR 191.
//
// Hint =>
// 1. Use a single print statement to display multiline text and variables.
// 2. Profit = selling price - cost price
// 3. Profit Percentage = profit / cost price * 100
//
// I/P => NONE
//
// O/P =>
// The Cost Price is INR ___ and Selling Price is INR ___
//
// The Profit is INR ___ and the Profit Percentage is ___

public class ProfitCalculator {
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;

        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100;

        System.out.printf(
            "The Cost Price is INR %.2f and Selling Price is INR %.2f\n"
            + "The Profit is INR %.2f and the Profit Percentage is %.2f%%",
            costPrice, sellingPrice, profit, profitPercentage
        );
    }
}
