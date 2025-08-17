/*Q8] Write a program in java to accept a string/sentence and find the frequency of given alphabets.
display the longest word and the length of the longest word present in the string.
Sample i/p: WE ARE LIVING IN COMPUTER WORLD
                    Enter an alphabets whose frequency is to be checked :E
Sample o/p: The frequency of 'E' is 3
*/

package day_1_String;

import java.util.Scanner;

public class StringDemo_8_Q8 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a sentence: ");
		String sentence = scanner.nextLine();

		System.out.print("Enter an alphabet whose frequency is to be checked: ");
		char alphabet = scanner.next().charAt(0);

		int frequency = 0;
		for (int i = 0; i < sentence.length(); i++) {
			if (Character.toUpperCase(sentence.charAt(i)) == Character.toUpperCase(alphabet)) {
				frequency++;
			}
		}

		String[] words = sentence.split(" ");
		String longestWord = words[0];
		for (String word : words) {
			if (word.length() > longestWord.length()) {
				longestWord = word;
			}
		}

		System.out.println("The frequency of '" + alphabet + "' is " + frequency);
		System.out.println("The longest word is '" + longestWord + "' with length " + longestWord.length());

		scanner.close();
	}
}
