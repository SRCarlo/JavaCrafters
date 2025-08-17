
public class Lab_2_P3_EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lab_2_P3_Employee emp1 = new Lab_2_P3_Employee();
		emp1.setEmployeeId(101);
		emp1.setEmployeeName("Joker");
		emp1.setBasicSalary(500000);
		emp1.setMedical(3000);
		emp1.displayEmployeeDetails();

		System.out.println();
		System.out.println("------------------------------------------------");

		Lab_2_P3_Employee emp2 = new Lab_2_P3_Employee(102, "Cyber", 600000, 4000);
		emp2.displayEmployeeDetails();
	}

}
