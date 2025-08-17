import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteFile2 {
	public static void main(String[] args) throws IOException {
		FileInputStream fin = null;
		FileOutputStream fout = null;
		try {
			fin = new FileInputStream("file.txt");
			fout = new FileOutputStream("file1.txt");

			int info;
			while ((info = fin.read()) != -1) {
				fout.write(info);
			}
			System.out.println("Data Copied Succefully Of both Files...");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (fin != null)
				fin.close();
			if (fout != null)
				fout.close();
		}

	}

}
