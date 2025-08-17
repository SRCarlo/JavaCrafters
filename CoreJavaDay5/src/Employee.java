
class Employee {
	String empName;
	double salary;
	int empId;

	public Employee(String empName, double salary, int empId) {
		this.empName = empName;
		this.salary = salary;
		this.empId = empId;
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

	public void displayDetails() {
		System.out.println("Employee ID: " + empId + ",Employee Name: " + empName + ",Employee Salary: " + salary);
	}

	public static void calculateAvgSal(Employee emp1, Employee emp2, Employee emp3) {
		double avgSalary = (emp1.salary + emp2.salary + emp3.salary) / 3;
		System.out.println("Average Salary: " + avgSalary);
	}

	@Override
	public String toString() {
		return "Employee [Employee Name=" + empName + ", Salary=" + salary + ", Employee Id=" + empId + "]";
	}

}
