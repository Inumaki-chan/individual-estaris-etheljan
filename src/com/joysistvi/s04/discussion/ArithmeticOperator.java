package com.joysistvi.s04.discussion;

public class ArithmeticOperator {

    public static void main(String[] args) {
        // + - * / %-modulo/modules
        // increment

        /*
        int x = 20;
        int y = 45;
        int sum = x + y;

        System.out.println("The sum of two numbers is " + (x + y));
        // or
        System.out.println("The sum of two numbers is " + sum);

        System.out.println(x + y);  // Addition
        System.out.println(x - y);  // Subtraction
        System.out.println(x * y);  // Multiplication
        System.out.println(y / x);  // Division
        System.out.println(y % x);  // Reminder/Modulo
        */

        // Print Formatted
        /*
            %s -> String
            %d -> Integer
            %f -> Floating point

         */
        String name = "winter";
        int age = 30;
        float grade = 30.56565f;
        System.out.printf("Hi %s, age %d, grade: %.2f", name, age, grade);
    }
}
