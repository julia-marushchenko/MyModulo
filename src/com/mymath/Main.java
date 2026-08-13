/**
 *  Java program to use operation modulo.
 */

package com.mymath;

import java.util.Scanner;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating Scanner instance to read a number.
        Scanner scanner = new Scanner(System.in);

        // Asking for a number.
        System.out.println("Please enter a number:");

        // Reading number from console.
        int number = Integer.valueOf(scanner.nextLine());

        // Using % modulo operator.
        if(number % 400 == 0) {
            System.out.println("The number " + number + " is divisible by four hundred");
        } else {
            System.out.println("The number " + number + " is not divisible by four hundred");
        }

        // Closing the resources.
        scanner.close();
    }
}
