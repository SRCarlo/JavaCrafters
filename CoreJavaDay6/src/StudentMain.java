
public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s = new Student();

		int marks[] = { 99, 89, 87, 75, 80 };

		s.calculateMarks("Cyber", 88, 77, 98, 77, 90);
		System.out.println("------------------------------------------------------");
		s.calculateMarks("Ninja", marks);

	}

}
