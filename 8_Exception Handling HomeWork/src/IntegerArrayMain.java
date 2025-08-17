import java.util.Scanner;

public class IntegerArrayMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
		IntegerArray integerArray = new IntegerArray(5);

		for (int i = 0; i < 5; i++) {
			try {
				System.out.print("Enter an integer for position " + i + ": ");
				int value = Integer.parseInt(scanner.nextLine());

				integerArray.setValue(i, value);
			} catch (NumberFormatException e) {
				System.out.println("Error: Please enter a valid integer.");
				i--;
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println("Error: " + e.getMessage());
				i--;
			} catch (Exception e) {
				System.out.println("An unexpected error occurred: " + e.getMessage());
			}
		}
		System.out.println("----------------------------------------------------------------");
		System.out.println("You entered the following values:");
		for (int i = 0; i < 5; i++) {
			System.out.println("Position " + i + ": " + integerArray.getValue(i) + ".");
		}

		scanner.close();
	}
}
