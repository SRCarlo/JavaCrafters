
public class Ex2_FindLengthMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ex2_FindLength lengthCalculator = (str) -> str.length();

		String testString = "Hello, World!";
		int length = lengthCalculator.calculateLength(testString);

		System.out.println("Length of the string \"" + testString + "\" is: " + length + ".");
	}
}
