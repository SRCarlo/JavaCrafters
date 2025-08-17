
public class Student {
	private String studentId, studentName, studentAddress, collegeName;
//	private char Y, N;
	

	public Student() {
//		studentId = "S10";
//		studentName = "Joker";
//		studentAddress = "America";
		collegeName = "ABC Techinacal Institute";
	}

	public Student(String studentId, String studentName, String studentAddress) {
		this();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentAddress = studentAddress;
	}

	public Student(String studentId, String studentName, String studentAddress, String collegeName) {
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentAddress = studentAddress;
		this.collegeName = collegeName;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getStudentAddress() {
		return studentAddress;
	}

	public void setStudentAddress(String studentAddress) {
		this.studentAddress = studentAddress;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public void display() {

		System.out.println("Student Id: " + studentId + ".");
		System.out.println("Student Name: " + studentName + ".");
		System.out.println("Student Address: " + studentAddress + ".");
		System.out.println("Student College Name: " + collegeName + ".");

	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentAddress=" + studentAddress
				+ ", collegeName=" + collegeName + "]";
	}
	
	

}
