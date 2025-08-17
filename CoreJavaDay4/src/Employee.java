
public class Employee {
	private String empName;
	private double salary;
	private int empId;

	public static int empInit;
	public static double totalSalary;
	public static double avgSalary;
	public static int empCount;

	static {
		empInit = 101;
		totalSalary = 0;
		empCount = 0;
	}

	public Employee() {
		empName = "Cyber";
		salary = 99999.00;
		empId = empInit++;
		empCount++;
	}

	public Employee(String empName, double salary) {
		this.empName = empName;
		this.salary = salary;
		this.empId = empInit++;
		totalSalary += salary;
		empCount++;

	}

	public void setempName(String empName) {
		this.empName = empName;
	}

	public void setsalary(double salary) {
		this.salary = salary;
	}

	public void setempId(int empId) {
		this.empId = empId;
	}

	public String getempName() {
		return empName;
	}

	public double getsalary() {
		return salary;
	}

	public int getempId() {
		return empId;
	}

	public static void calculateAvgSal() {
		System.out.println("Total Salary Of " + empCount + " Employee is " + totalSalary + ".");
		System.out.println("----------------------------------------------");
		avgSalary = totalSalary / empCount;
		System.out.println("Average salary of " + empCount + " Employees is " + avgSalary + ".");

	}

	public void displayDetails() {
		System.out.println("Employee Name:" + empName + ".");
		System.out.println("Employee Salary:" + salary + ".");
		System.out.println("Employee Id:" + empId + ".");

	}

	@Override
	public String toString() {
		return "Employee [EmpName=" + empName + ", Salary=" + salary + ", EmpId=" + empId + "].";
	}

}
