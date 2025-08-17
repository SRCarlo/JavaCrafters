
public class StudentDetailsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Student Details.............");
		StudentDetails student = new StudentDetails(101, "Ninja", 89.5f);
		student.printStudentDetails();
		System.out.println("---------------------------------");

		student.setRollNo(102);
		student.setName("Cyber");
		student.setPercentage(92.3f);

		System.out.println("\nUpdated Student Details:");
		student.printStudentDetails();
		System.out.println("---------------------------------");
		
		System.out.println(student);
	}

}
