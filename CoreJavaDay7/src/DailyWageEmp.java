
public class DailyWageEmp extends Employee {
	private int days;
	private float wages;

	public DailyWageEmp() {
		super();
	}

	public DailyWageEmp(int empId, String empName, double basicSalary, int days) {
		super(empId, empName, basicSalary);
		this.days = days;
	}

	@Override
	public void calculateSalary() {
		super.calculateSalary();
		wages = (float) basicSalary / 30;

		grossSalary = wages * days;
		System.out.println("Employee Salary For a " + days + " days is : " + grossSalary + ".");

	}
}
