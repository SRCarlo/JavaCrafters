
public class Employee {
	private String empName;
	private double salary;
	private int empId;
	private Address address;

	private static int empInt;
	private static double totalSalary;
	private static int empCount;
	private static double avgSalary;

	static {
		empInt = 101;
		totalSalary = 0;
		empCount = 0;
	}

	public Employee(String empName, double salary, int empId, Address address) {
		this.empName = empName;
		this.salary = salary;
		this.address = address;
		this.empId = empInt++;
		totalSalary += salary;
		empCount++;

	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	public void displayDetails() {
		System.out.println("Employee Name :" + empName + ".");
		System.out.println("Salary :" + salary + ".");
		System.out.println("Employee ID : " + empId + ".");
	}

	@Override
	public String toString() {
		return "Employee Name is " + empName + "\nSalary is " + salary + "\nEmployee Id is " + empId + "\n" + address
				+ ".";
	}

	public static void calculateAvgSal() {
		avgSalary = totalSalary / empCount;
		System.out.println("Average salary of 3 Employees is " + avgSalary);
	}
}
