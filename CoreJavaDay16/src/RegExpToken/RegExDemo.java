package RegExpToken;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Pattern p = Pattern.compile("The Show Must Go On !");
		Matcher m = p.matcher("The Show Must Go On ! hello Welcome");

		if (m.find()) {
			System.out.println("String is Present..............");

		}
	}

}
