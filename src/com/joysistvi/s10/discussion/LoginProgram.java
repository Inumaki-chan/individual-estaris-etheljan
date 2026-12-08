package com.joysistvi.s10.discussion;

import java.util.Scanner;

public class LoginProgram {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String registeredEmail = "ej@gmail.com";
        String registeredPassword = "Ilyjava";

        for (int attempts = 1; attempts <= 3; attempts++) {

            System.out.println("\n===== STUDENT LOGIN SYSTEM =====");

            System.out.print("Enter Email: ");
            String email = input.nextLine();

            System.out.print("Enter Password: ");
            String password = input.nextLine();

            if (email.equals(registeredEmail) &&
                    password.equals(registeredPassword)) {

                System.out.println("\n============================");
                System.out.println("   LOGIN SUCCESSFUL!");
                System.out.println("   WELCOME, STUDENT!");
                System.out.println("============================");

                input.close();
                return;

            } else {

                System.out.println("\nINVALID EMAIL OR PASSWORD!");
                System.out.println("Attempts: " + attempts + "/3");

                if (attempts == 3) {
                    System.out.println("\n============================");
                    System.out.println("     ACCOUNT LOCKED!");
                    System.out.println("  You reached the maximum Attemps!");
                    System.out.println("============================");
                } else {
                    System.out.println("Please try again.");
                }
            }
        }

        input.close();
    }
}
