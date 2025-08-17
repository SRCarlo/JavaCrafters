
public class Student implements Printable {
	private int rollNo;
	private String name;
	private float percentage;

	public Student() {
		rollNo = 10;
		name = "Naoe";
		percentage = 89.9f;
	}

	@Override
	public void print() {
		System.out.println(
				"Studentroll No is : " + rollNo + "\nName is : " + name + "\nPercentage is : " + percentage + ".");
	}

}
