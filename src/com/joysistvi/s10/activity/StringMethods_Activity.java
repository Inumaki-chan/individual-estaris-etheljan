
package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // 1. contains() - Checks if the string contains specific text.
        String sentence = "I am learning Java programming.";
        System.out.println("contains(): " + sentence.contains("Java"));

        // 2. endsWith() - Checks if the string ends with specific text.
        String filename = "activity.java";
        System.out.println("endsWith(): " + filename.endsWith(".java"));

        // 3. startsWith() - Checks if the string starts with specific text.
        String name = "Ethel Estaris";
        System.out.println("startsWith(): " + name.startsWith("Ethel"));

        // 4. indexOf() - Finds the first position of a specified character.
        String word = "Programming";
        System.out.println("indexOf(): " + word.indexOf("g"));

        // 5. trim() - Removes whitespace at the beginning and end.
        String message = "   Hello Java!   ";
        System.out.println("trim(): " + message.trim());

        // 6. replace() - Replaces a specific character or text.
        String greeting = "Hello World";
        System.out.println("replace(): " + greeting.replace("World", "Java"));

        // 7. toCharArray() - Converts a string into a character array.
        String language = "JAVA";
        char[] characters = language.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        // 8. String.valueOf() - Converts a number into a string.
        int number = 100;
        String convertedNumber = String.valueOf(number);
        System.out.println("valueOf(): " + convertedNumber);

    }
}
