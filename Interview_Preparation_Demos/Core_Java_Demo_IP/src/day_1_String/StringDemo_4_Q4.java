/*Q4]  Write a program in java to accept a string/word and display the new string after removing all
the vowels present in it.
SampLe i/p: COMPUTER APPLICATIONS
Sample o/p: CMPTR PPLCTNS   
*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_4_Q4 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String to Remove Vowel : ");

		String input = sc.nextLine();
		String result = "";

		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);

			if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' && ch != 'A' && ch != 'E' && ch != 'I'
					&& ch != 'O' && ch != 'U') {
				result = result + ch;
			}
		}
		System.out.println("New string after removing vowels: " + result);
		sc.close();

	}

}
