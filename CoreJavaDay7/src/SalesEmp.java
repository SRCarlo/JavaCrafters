
public class SalesEmp extends Employee {
	private float incentive;

	public SalesEmp() {
		super();
	}

	public SalesEmp(int empId, String empName, double basicSalary, float incentive) {
		super(empId, empName, basicSalary);
		this.incentive = incentive;
	}

	@Override
	public void calculateSalary() {
		super.calculateSalary();
		grossSalary = basicSalary + (basicSalary * incentive);
		System.out.println("Employee Salary with Incentive is : " + grossSalary + ".");
	}

	@Override
	public String toString() {
		return super.toString() + "\nSales Employee Gross Salary is : " + grossSalary + ".";
	}
}
