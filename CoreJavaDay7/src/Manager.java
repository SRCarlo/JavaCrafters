
public class Manager extends Employee {
	private int extraSalary;

	public Manager() {
		super();
	}

	public Manager(int empId, String empName, int basicSalary, int extraSalary) {
		super(empId, empName, basicSalary);
		this.extraSalary = extraSalary;
	}

	@Override
	public void calculateSalary() {
		super.calculateSalary();
		grossSalary = grossSalary + extraSalary;
		System.out.println("Gross Salary For Manager is : " + grossSalary);
	}

	@Override
	public String toString() {
		return super.toString() + "\nEmployee Extra Salary is : " + extraSalary + ".";
	}
	

}
