
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee emp1 = new Employee("Cyber", 50000, 101);
		Employee emp2 = new Employee("Ninja", 60000, 102);
		Employee emp3 = new Employee("Joker", 55000, 103);
		System.out.println("--------------------------------------------------------\n");
//		System.out.println(emp1);
//		System.out.println(emp2);
//		System.out.println(emp3);

		emp1.displayDetails();
		System.out.println("--------------------------------------------------------\n");
		emp2.displayDetails();
		System.out.println("--------------------------------------------------------\n");
		emp3.displayDetails();
		System.out.println("--------------------------------------------------------\n");

		Employee.calculateAvgSal(emp1, emp2, emp3);
	}

}
