
public class Student {

	private int rollNo;
	private String name;
	private float percentage;
	
	public void initstudent(int r,String n,float p) {
		rollNo = r;
		name = n;
		percentage = p;	
	}
	public void displayStudent() {
		System.out.println("Student Details");
		System.out.println("* Roll Number:"+rollNo+".");
		System.out.println("* Student Name:"+name+".");
		System.out.println("* Percentage:"+percentage+".");
	}
}
