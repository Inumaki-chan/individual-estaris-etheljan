
package com.joysistvi.s10.activity;

import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // 1. contains() - Checks if the word contains a specific text.
        String sentence = "I am learning Java Programming";
        System.out.println("contains(): " + sentence.contains("Java"));

        // 2. endsWith() - Checks if the string ends with the specified text.
        String filename = "activity.java";
        System.out.println("endsWith(): " + filename.endsWith(".java"));

        // 3. startsWith() - Checks if the string starts with the specified text.
        String greeting = "Good Morning!";
        System.out.println("startsWith(): " + greeting.startsWith("Good"));

        // 4. indexOf() - Finds the position of the first occurrence of a character.
        String language = "Java Programming";
        System.out.println("indexOf(): " + language.indexOf("P"));

        // 5. trim() - Removes whitespace from the beginning and end.
        String name = "   Ethel Estaris   ";
        System.out.println("trim(): " + name.trim());

        // 6. replace() - Replaces a specific word with another word.
        String message = "I love Python";
        System.out.println("replace(): " + message.replace("Python", "Java"));

        // 7. toCharArray() - Converts a string into an array of characters.
        String word = "HELLO";
        char[] characters = word.toCharArray();
        System.out.println("toCharArray(): " + Arrays.toString(characters));

        // 8. String.valueOf() - Converts an integer into a string.
        int age = 23;
        String ageString = String.valueOf(age);
        System.out.println("valueOf(): " + ageString);

        // 9. equalsIgnoreCase() - Compares two strings without considering uppercase or lowercase.
        String password1 = "Java123";
        String password2 = "java123";
        System.out.println("equalsIgnoreCase(): " + password1.equalsIgnoreCase(password2));

    }
}
