import java.io.File;

public class File_1 {
	public static void main(String[] args) {
		File file1 = new File("file.txt");
		try {
			if (!file1.exists()) {
				file1.createNewFile();
				System.out.println("File is Created....");
			} else
				System.out.println("File Already Exits....");
		} catch (Exception e) {
			e.printStackTrace();
		}

		File file2 = new File("file1.txt");
		try {
			if (!file2.exists()) {
				file2.createNewFile();
				System.out.println("File is Created....");
			} else
				System.out.println("File Already Exits....");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
