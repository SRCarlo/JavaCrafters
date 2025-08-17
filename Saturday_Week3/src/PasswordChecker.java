import java.util.Scanner;

public class PasswordChecker {
	private String username, password;

	public PasswordChecker() {
		username = "Naoe";
		password = "naoe@000001";
	}

	public PasswordChecker(String username, String password) {
		this.username = username;
		this.password = password;
	}

	public static void main(String[] args) {
		System.out.print("Please Enter your Username : ");
		Scanner sc = new Scanner(System.in);
		String username = sc.nextLine();
		System.out.print("Enter your Password : ");
		String password = sc.nextLine();

		int uppercaseCount = 0;
		int lowercaseCount = 0;
		int specialCharCount = 0;

		for (int i = 0; i < password.length(); i++) {
			char ch = password.charAt(i);

			if (Character.isUpperCase(ch)) {
				uppercaseCount++;
			} else if (Character.isLowerCase(ch)) {
				lowercaseCount++;
			} else if (ch == '@' || ch == '*' || ch == '#') {
				specialCharCount++;
			}
		}

		if (password.length() < 8) {
			System.out.println("Your password is too short. It must be at least 8 characters long.");
		} else if (uppercaseCount == 0) {
			System.out.println("Your password must contain at least one uppercase letter.");
		} else if (lowercaseCount == 0) {
			System.out.println("Your password must contain at least one lowercase letter.");
		} else if (specialCharCount == 0) {
			System.out.println("Your password must contain at least one special character (@, *, #).");
		} else {
			System.out.println("Password is valid.");
		}

		sc.close();
	}

}