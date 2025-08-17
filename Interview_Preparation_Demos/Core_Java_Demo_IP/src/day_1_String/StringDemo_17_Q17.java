/*Write a program to accept a string and display the string in a reverse order.
Sample i/p:  COMPUTER IS FUN
Sample o/p:  FUN IS COMPUTER 

*/

package day_1_String;

import java.util.*;

public class StringDemo_17_Q17 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String input = sc.nextLine();

		List<String> words = Arrays.asList(input.split(" "));
		Collections.reverse(words);
		String reversed = String.join(" ", words);

		System.out.println("\nOriginal string: " + input);
		System.out.println("Reversed string: " + reversed);
		sc.close();
	}
}
