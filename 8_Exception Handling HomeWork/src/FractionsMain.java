import java.util.Scanner;

public class FractionsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);

		try
		{
			System.out.print("Enter the numerator: ");
			int numerator = Integer.parseInt(scanner.nextLine());

			System.out.print("Enter the denominator: ");
			int denominator = Integer.parseInt(scanner.nextLine());

			Fractions fraction = new Fractions(numerator, denominator);
			System.out.println("The fraction is: " + fraction);
		}
		catch (NumberFormatException e) {
			System.out.println("Error: Please enter valid integer numbers.");
		}
		catch (ArithmeticException e) {
			System.out.println("Error: " + e.getMessage());
		}
		catch (Exception e) {
			System.out.println("An unexpected error occurred: " + e.getMessage());
		} finally {
			scanner.close();
		}
	}
}
