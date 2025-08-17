import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class ExDemo {
	public void readFile() throws FileNotFoundException {
		FileInputStream fin = null;
		fin = new FileInputStream("Student txt");

	}

	public void calculate() throws ArithmeticException {
		int num = 10, num1 = 0, ans;
		if (num1 != 0)
			ans = num / num1;
		else
			throw new ArithmeticException("Num1 can't be 0....");
	}

}
