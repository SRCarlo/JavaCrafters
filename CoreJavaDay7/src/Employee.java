
public class Employee {
	protected int empId;
	protected String empName;
	protected double basicSalary, hra, da, grossSalary;

	public Employee() {

	}

	public Employee(int empId, String empName, double basicSalary) {
		this.empId = empId;
		this.empName = empName;
		this.basicSalary = basicSalary;

	}

	@Override
	public String toString() {
		return "Employee Id is : " + empId + "\nEmployee Name is : " + empName + "\nBasic Salary of Employee is : "
				+ basicSalary + ".";
	}

	public void calculateSalary() {
		hra = basicSalary * 0.8;
		da = basicSalary * 0.7;
		grossSalary = basicSalary + hra + da;
		System.out.println("Gross Salary is : " + grossSalary);
	}

}
