
public class CollegeMain {
	private static void showStudent(CollegeStudent student) {
		System.out.println(student);
		if (student instanceof GraduatedStudent) {
			GraduatedStudent gradStudent = (GraduatedStudent) student;
			System.out.println("CGPA: " + gradStudent.getCgpa() + "\nInternship: " + gradStudent.hasInternship());
		}
		System.out.println();
	}

	public static void main(String[] args) {
		Administration admin = new Administration();
		CollegeStudent student1 = admin.getStudent();
		CollegeStudent student2 = admin.getStudent();
		System.out.println("Student 1 Details:");
		showStudent(student1);
		
		System.out.println("______________________________\n");
		
		System.out.println("Student 2 Details:");
		showStudent(student2);
	}

}
