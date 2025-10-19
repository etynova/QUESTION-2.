/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.myexam.forloop;

/**
 *
 * @author VU-STUDENT
 */
import java.util.Scanner;

public class ForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final double INTEREST_RATE = 0.05; // 5%

        System.out.print("Enter number of teachers: ");
        int numTeachers = scanner.nextInt();

        // (i) Using For Loop
        System.out.println("\n--- Using FOR Loop ---");
        for (int i = 1; i <= numTeachers; i++) {
            System.out.print("Enter principal amount for teacher " + i + ": ");
            double principal = scanner.nextDouble();
            System.out.print("Enter time period (years): ");
            int time = scanner.nextInt();
            
            double investmentValue = principal * Math.pow(1 + INTEREST_RATE, time);
            System.out.printf("Teacher %d investment value: %.2f\n\n", i, investmentValue);
        }
    }
}
