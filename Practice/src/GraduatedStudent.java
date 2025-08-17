public class GraduatedStudent extends CollegeStudent {
	private double cgpa;
	private boolean internship;

	public GraduatedStudent() {

		this.cgpa = 0.0;
		this.internship = false;
	}

	public GraduatedStudent(String name, String branch, int year, double cgpa, boolean internship) {
		super(name, branch, year);
		this.cgpa = cgpa;
		this.internship = internship;
	}

	public double getCgpa() {
		return cgpa;
	}

	public void setCgpa(double cgpa) {
		this.cgpa = cgpa;
	}

	public boolean hasInternship() {
		return internship;
	}

	public void setInternship(boolean internship) {
		this.internship = internship;
	}

	@Override
	public String toString() {
		return super.toString() + "\nCGPA: " + cgpa + "\nInternship: " + internship;
	}

	@Override
	public GraduatedStudent getStudentDetails() {
		return this;
	}
}
