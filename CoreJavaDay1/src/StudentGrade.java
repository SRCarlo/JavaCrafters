
public class StudentGrade {
	private String name;
	private int rollNo, mark1, mark2, mark3, mark4, mark5;

	public void setDetails(String studentName, int studentRollNo, int m1, int m2, int m3, int m4, int m5) {
		name = studentName;
		rollNo = studentRollNo;
		mark1 = m1;
		mark2 = m2;
		mark3 = m3;
		mark4 = m4;
		mark5 = m5;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public int getMark1() {
		return mark1;
	}

	public void setMark1(int mark1) {
		this.mark1 = mark1;
	}

	public int getMark2() {
		return mark2;
	}

	public void setMark2(int mark2) {
		this.mark2 = mark2;
	}

	public int getMark3() {
		return mark3;
	}

	public void setMark3(int mark3) {
		this.mark3 = mark3;
	}

	public int getMark4() {
		return mark4;
	}

	public void setMark4(int mark4) {
		this.mark4 = mark4;
	}

	public int getMark5() {
		return mark5;
	}

	public void setMark5(int mark5) {
		this.mark5 = mark5;
	}

	public int getTotalMarks() {
		return mark1 + mark2 + mark3 + mark4 + mark5;
	}

	double getPercentage() {
		int total = getTotalMarks();
		return total / 5;
	}

	String getGrade(double percentage) {
		if (percentage > 85) {
			return "A+";
		} else if (percentage > 75) {
			return "A";
		} else if (percentage > 60) {
			return "B";
		} else if (percentage > 50) {
			return "C";
		} else if (percentage > 35) {
			return "Pass";
		} else {
			return "Fail";
		}
	}

	public void displayDetails() {
		double percentage = getPercentage();
		String grade = getGrade(percentage);
		System.out.println("Name: " + name + ".");
		System.out.println("Roll No: " + rollNo + ".");
		System.out.println("Total Marks: " + getTotalMarks() + ".");
		System.out.println("Percentage: " + percentage + "%.");
		System.out.println("Grade: " + grade + ".");
	}

}
