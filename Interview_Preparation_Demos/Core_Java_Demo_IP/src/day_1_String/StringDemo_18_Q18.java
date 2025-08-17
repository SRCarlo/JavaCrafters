/*
Q18] Write a Program to input a string and print the character which occur maximum no of times within a string.
Sample i/p: James Gosling developed java
Sample o/p: The character with maximum no of times: e         

*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_18_Q18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.nextLine();

		str = str.replace(" ", "");
		char maxChar = ' ';
		int maxCount = 0;

		for (int i = 0; i < str.length(); i++) {
			char Currentstring = str.charAt(i);
			int count = 0;

			for (int j = 0; j < str.length(); j++) {
				if (str.charAt(j) == Currentstring) {
					count++;
				}
			}
			if (count > maxCount) {
				maxCount = count;
				maxChar = Currentstring;
			}
		}
		System.out.println("The character with maximum no of times : " + maxChar);
		sc.close();
	}
}
