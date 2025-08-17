/*
 Q10] Write a program to accept a string/sentence in upper case and Display the longest word and the length of the longest word present in the string.
Sample i/p: "TATA FOOTBALL ACADEMY WILL PLAY AGAINST MOHAN BAGAN"
Sample o/p: The longest word : FOOTBALL : The length of word :8 
*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_10_Q10 {

	public static void main(String[] args) {
		int max_len = 0, len = 0;
		String w = "", max_word = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");
		String str = sc.nextLine();
		str = str.trim();
		str = str + ' ';
		for (int i = 0; i < str.length(); i++) {
			char x = str.charAt(i);
			if (x != ' ') {
				w = w + x;

			} else {
				len = w.length();
				if (len > max_len) {
					max_word = w;
					max_len = len;
				}
				w = "";
			}
		}
		System.out.println(" The Longest Word : " + max_word + "." + "\n The Length of Word ("+max_word+") is : " + max_len + ".");
		sc.close();
	}

}
