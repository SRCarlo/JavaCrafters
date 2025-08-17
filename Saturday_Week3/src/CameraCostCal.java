import java.util.InputMismatchException;
import java.util.Scanner;

public class CameraCostCal {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		try {
			System.out.print("Enter the total cost of the CCTV cameras: ");
			double totalCost = scanner.nextDouble();

			System.out.print("Enter the number of cameras purchased: ");
			int no = scanner.nextInt();

			if (no == 0) {
				throw new ArithmeticException("Cannot divide by zero. Enter the number of cameras purchased.");
			}

			double costPerCamera = totalCost / no;
			System.out.println("Cost per camera: " + costPerCamera);

		} catch (InputMismatchException e) {
			System.out.println("Input is not a number. Please enter valid numeric values.");
		} catch (ArithmeticException e) {
			System.out.println(e.getMessage());
		} finally {
			scanner.close();
		}
	}
}
