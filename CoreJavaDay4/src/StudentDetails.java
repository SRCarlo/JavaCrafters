
public class StudentDetails {
	private int rollNo;
	private String name;
	private float percentage;

	public StudentDetails(int r, String n, float p) {
		rollNo = r;
		name = n;
		percentage = p;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int r) {
		rollNo = r;
	}

	public String getName() {
		return name;
	}

	public void setName(String n) {
		name = n;
	}

	public float getPercentage() {
		return percentage;
	}

	public void setPercentage(float p) {
		percentage = p;
	}

	public void printStudentDetails() {
		System.out.println("Roll No: " + rollNo);
		System.out.println("Name: " + name);
		System.out.println("Percentage: " + percentage + "%");
	}

	@Override
	public String toString() {
		return "StudentDetails [RollNo=" + rollNo + ", Name=" + name + ", Percentage=" + percentage + "]";
	}
	
	

}
