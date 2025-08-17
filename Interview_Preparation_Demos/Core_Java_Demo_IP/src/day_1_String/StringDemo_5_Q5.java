/*Q5] Write a program to input a word/string, count all the alphabets excluding  vowels present in
the word/string and display the result.

Sample i/p: Happy New Year
Sample o/p: no of alphabets excluding vowels = 8

*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_5_Q5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String input = sc.nextLine();
		int count = 0;

		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);

			if ((ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') && !(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o'
					|| ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')) {
				count++;
			}
		}
		System.out.println("Number of alphabets excluding vowels is : " + count);
		sc.close();

	}

}
