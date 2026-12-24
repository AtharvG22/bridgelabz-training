// 9. Rewrite program 8 to do the countdown using the for-loop

package com.capgemini.training.controlflow;

import java.util.Scanner;

public class RocketCountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int counter = input.nextInt();

        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        input.close();
    }
}
