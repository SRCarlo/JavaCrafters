import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialized {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		FileInputStream fin = new FileInputStream("serial.txt");
		ObjectInputStream objIn = new ObjectInputStream(fin);
		Student s1 = (Student) objIn.readObject();
		Student s2 = (Student) objIn.readObject();
		System.out.println(s1);
		System.out.println(s2);
		objIn.close();
		fin.close();

	}

}
