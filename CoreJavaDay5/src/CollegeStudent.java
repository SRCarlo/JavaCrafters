
public class CollegeStudent {

	private String name;
	private String branch;
	private int year;

	public CollegeStudent() {
	}

	public CollegeStudent(String name, String branch, int year) {
		this.name = name;
		this.branch = branch;
		this.year = year;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBranch() {
		return branch;
	}

	public void setBranch(String branch) {
		this.branch = branch;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String toString() {
		return " Student Name: " + name + ", Student Branch: " + branch + ", Education Year: " + year + ".";
	}
}

class Administration {
	public CollegeStudent getStudent() {
		CollegeStudent student = new CollegeStudent("Cyber", "AeroSpace", 3);
		return student;
	}
}
