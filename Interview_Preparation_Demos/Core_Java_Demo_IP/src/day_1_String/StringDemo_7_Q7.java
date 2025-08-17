/*
 Q7]Write a program in java to accept a name containing three words and  display the surname first followed by the first and middle names.
 Sample i/p: MOHANDAS KARAMCHAND GANDHI
 Sample o/p: GANDHI MOHANDAS KARAMCHAND  
 
 */

package day_1_String;

import java.util.Scanner;

public class StringDemo_7_Q7 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String : ");

		String name = sc.nextLine();
		name = name.trim();
		int n = name.length();
		int last = name.lastIndexOf(' ');
		name = name.substring(last, n) + ' ' + name.substring(0, last);
		System.out.println(name);
		sc.close();

	}

}
