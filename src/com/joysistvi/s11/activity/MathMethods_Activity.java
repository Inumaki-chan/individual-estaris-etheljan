
package com.joysistvi.s11.activity;

public class MathMethods_Activity {

    public static void main(String[] args) {

        int number = -25;
        System.out.println("Math.abs(): " + Math.abs(number));

        int num1 = 45;
        int num2 = 30;
        System.out.println("Math.max(): " + Math.max(num1, num2));

        int num3 = 18;
        int num4 = 35;
        System.out.println("Math.min(): " + Math.min(num3, num4));

        double base = 3;
        double exponent = 4;
        System.out.println("Math.pow(): " + Math.pow(base, exponent));

        double square = 144;
        System.out.println("Math.sqrt(): " + Math.sqrt(square));

        double decimal = 8.7;
        System.out.println("Math.round(): " + Math.round(decimal));

        double value1 = 6.3;
        System.out.println("Math.ceil(): " + Math.ceil(value1));

        double value2 = 9.8;
        System.out.println("Math.floor(): " + Math.floor(value2));

        double randomNumber = Math.random();
        System.out.println("Math.random(): " + randomNumber);

        double power = 2;
        System.out.println("Math.exp(): " + Math.exp(power));

    }
}
