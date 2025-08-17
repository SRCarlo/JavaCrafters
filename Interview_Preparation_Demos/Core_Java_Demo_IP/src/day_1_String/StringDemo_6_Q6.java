/*Q6] Write a program in java to accept a name(containing three word)and display only the initials(i.e first alphabet of each word).
 display the longest word and the length of the longest word present in the string.
 Sample i/p: LAL KRISHNA ADVANI
 Sample o/p: L K A ` 
 */
package day_1_String;

import java.util.Scanner;

public class StringDemo_6_Q6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();
		str = str.trim();
		str = ' ' + str;

		char x;
		for (int i = 0; i < str.length(); i++) {
			x = str.charAt(i);
			if (x == ' ') {
				System.out.print(str.charAt(i+1) + " ");
			}
		}
		sc.close();

	}

}
