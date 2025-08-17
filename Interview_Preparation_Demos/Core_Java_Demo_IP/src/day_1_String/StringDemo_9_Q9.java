/*
Q9] A man has written a statement as "My name is Alok Kumar Gupta and my age is 45 years".
Later on he realized that he had declared his name as Alok instead of Ashok and age 45 instead of
35.
Write a Program in java to correct his age in the predicted statement. Display the o/p as
Sample o/p: My name is Ashok Kumar Gupta and my age is 35 years.

*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_9_Q9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String statement = "My name is Alok Kumar Gupta and my age is 45 years.";

        System.out.print("Enter the correct name: ");
        String correctName = scanner.nextLine();

        System.out.print("Enter the correct age: ");
        String correctAge = scanner.nextLine();

        statement = statement.replace("Alok", correctName);
        statement = statement.replace("45", correctAge);

        System.out.println("\nCorrected Statement: ");
        System.out.println(statement);

        scanner.close();
    }
}

