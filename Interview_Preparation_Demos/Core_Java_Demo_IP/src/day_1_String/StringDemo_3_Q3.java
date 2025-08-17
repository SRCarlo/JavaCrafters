/*Q3] Write a program to accept a character if it is a letter then display the case  i.e. lower or upper,otherwise check whether it is digit or special character
 Sample I/p: p
 Sample o/p: p is a letter
                    p is in lower case.
*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_3_Q3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Character to check : ");

		char ch = sc.next().charAt(0);

		if (Character.isAlphabetic(ch)) {
			System.out.println(ch + " is a letter");

			if (ch == Character.toUpperCase(ch)) {
				System.out.println(ch + " is in upper case.");
			} else {
				System.out.println(ch + " is in lower case.");
			}
		} else if (Character.isDigit(ch)) {
			System.out.println(ch + " is a digit.");
		} else {
			System.out.println(ch + " is a special character.");
		}

		sc.close();
	}

}
