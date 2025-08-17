import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class serialize {
	public static void main(String[] args) throws FileNotFoundException, IOException {
		FileOutputStream out = new FileOutputStream("serial.txt");
		ObjectOutputStream obj = new ObjectOutputStream(out);
		Student s1 = new Student(1, "Naoe", 99);
		Student s2 = new Student(2, "Cyberstar", 98);

		obj.writeObject(s1);
		obj.writeObject(s2);
		System.out.println("Object Serialized Succefully.......");
		obj.close();
		out.close();

	}

}
