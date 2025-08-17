import java.io.FileNotFoundException;

public class ExceptionDemoMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExDemo ex = new ExDemo();
		try {
			ex.readFile();
			ex.calculate();
		} catch (FileNotFoundException e) {
			System.out.println("File Not Found.");
		} catch (ArithmeticException e) {
			System.err.println(e);
		}

	}

}
