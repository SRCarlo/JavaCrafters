/*Q1] Write a program to accept a two different characters & display the sum & difference of their ASCII values.
 	Sample I/P: A
                D
	Sample o/p:  The sum of ASCII values = 165
The difference of ASCII values =35
 */

package day_1_String;

import java.util.Scanner;

public class StringDemo_1_Q1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter First Character : ");
		char ch1 = sc.next().charAt(0);

		System.out.println("Enter Second Character : ");
		char ch2 = sc.next().charAt(0);

//		int sum =  + (int)ch2;
//		int diff = (int)ch1 - (int)ch2;

		int c1 = (int) ch1;
		int c2 = (int) ch2;

		System.out.println("ASCII Value for " + ch1 + " is : " + c1);
		System.out.println("ASCII Value for " + ch2 + " is : " + c2);
		System.out.println("Sum of ASCII Value is  : " + (c1 + c2));
		System.out.println("Difference of ASCII Value is  : " + (c1 - c2));
		sc.close();

	}

}
