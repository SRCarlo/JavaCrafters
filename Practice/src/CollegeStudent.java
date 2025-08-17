public class CollegeStudent {
	private String name;
	private String branch;
	private int year;

	public CollegeStudent() {
		this.name = "";
		this.branch = "";
		this.year = 0;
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

	@Override
	public String toString() {
		return "Name: " + name + "\nBranch: " + branch + "\nYear: " + year;
	}

	public CollegeStudent getStudentDetails() {
		return this;
	}
}
