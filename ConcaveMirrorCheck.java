/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.myexam.concavemirrorcheck;

/**
 *
 * @author VU-STUDENT
 */

import java.util.Scanner;

public class ConcaveMirrorCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // i) Accept object distance u and image distance v from the user
        System.out.print("Enter object distance u (cm): ");
        double u = scanner.nextDouble();
        System.out.print("Enter image distance v (cm): ");
        double v = scanner.nextDouble();

        // Make u negative for concave mirror
        u = -Math.abs(u);

        // ii) Calculate focal length f using mirror formula
        double f = 1 / ((1 / v) + (1 / u));

        // iii) Display focal length and check acceptability
        System.out.printf("Focal length f = %.2f cm\n", f);

        if (f >= 21.0 && f <= 25.0) {
            System.out.println("The mirror is acceptable.");
        } else {
            System.out.println("The mirror is not acceptable.");
        }

        scanner.close();
    }
}