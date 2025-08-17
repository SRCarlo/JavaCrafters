
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExceptionDemo {
	public static void main(String[] args) {
		FileInputStream fin = null;
		try {
			fin = new FileInputStream("Student.txt");
			System.out.println("Related to file.");

			int a[] = { 1, 2, 3, 4, 5 };
			for (int i = 0; i <= 5; i++) {
				System.out.println(a[i]);
			}
		} catch (FileNotFoundException e) {
			System.err.println("File not Found" + e);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Issue");
		} catch (Exception e) {
			System.out.println(e);
		} finally {
			try {
				if (fin != null)
					fin.close();
			} catch (IOException e) {
				e.printStackTrace();

			}
		}
		System.out.println("After File Input");

		System.out.println("Last");
	}
}
