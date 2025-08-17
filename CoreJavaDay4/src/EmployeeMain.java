
public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Employees Details....\n");
		Employee emp0 = new Employee();
		emp0.displayDetails();
		System.out.println("----------------------------------------------");

		Employee emp = new Employee("Joker", 80000);
		emp.displayDetails();
		System.out.println("----------------------------------------------");

		Employee emp1 = new Employee("Ninja", 99999);
		emp1.displayDetails();
		System.out.println("----------------------------------------------");

		Employee.calculateAvgSal();
		System.out.println("----------------------------------------------");
		
		System.out.println(emp0);

	}

}
