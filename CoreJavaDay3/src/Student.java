
public class Student {
	private int rollNo;
	private String name;
	private float percentage;
	private String sportName;

	public Student() {
		rollNo = 1;
		name = "Cyber";
		percentage = 99f;
		sportName = "Black";
	}

	public Student(int rollNo, String name, float percentage, String sportName) {
		this.rollNo = rollNo;
		this.name = name;
		this.percentage = percentage;
		this.sportName = sportName;
	}

	public Student(int rollNo, String name, float percentage) {
		this.rollNo = rollNo;
		this.name = name;
		this.percentage = percentage;
		sportName = "GTA";
	}

	public void setrollNo(int rollNo) {
		this.rollNo = rollNo;

	}

	public void setname(String name) {
		this.name = name;
	}

	public void setpercentage(float percentage) {
		this.percentage = percentage;
	}

	public void setsportName(String sportName) {
		this.sportName = sportName;
	}
	public int getrollNo() {
		return rollNo;
	}
	public String getname() {
		return name;
	}
	public float getpercentage() {
		return percentage;
	}
	public String getsportName() {
		return sportName;
	}
	public void displayAccount() {
		System.out.println("Student Roll Number:"+rollNo+".");
		System.out.println("Student Name:"+name+".");
		System.out.println("Student Percentages:"+percentage+".");
		System.out.println("Student Fav Sport Name:"+sportName+".");
	}
	
}
