/*Q2] Write a program to accept a alphabet in upper case or in lower case. Display the next alphabet
accordingly. i.e 'a' follows 'b' & 'z' follows 'a'.
*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_2_Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Alphabate in any case : ");
		char ch = sc.next().charAt(0);

		if (ch == 'z') {
			System.out.println("The next alphabet is: a");
		} else if (ch == 'Z') {
			System.out.println("The next alphabet is: A");
		} else {
			char nextChar = (char) (ch + 1);
			System.out.println("The next alphabet is: " + nextChar);
		}
		sc.close();

	}

}
