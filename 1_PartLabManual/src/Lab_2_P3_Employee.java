
public class Lab_2_P3_Employee {

	private int employeeId;
	private String employeeName;
	private float basicSalary;
	private float HRA;
	private float medical;
	private float PF;
	private float PT = 200;
	private float netSalary;
	private float grossSalary;

	public Lab_2_P3_Employee() {

		this.employeeId = 0;
		this.employeeName = "";
		this.basicSalary = 0;
		this.medical = 0;
	}

	public Lab_2_P3_Employee(int employeeId, String employeeName, float basicSalary, float medical) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		this.medical = medical;
		calculateSalaries();
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public float getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(float basicSalary) {
		this.basicSalary = basicSalary;
		calculateSalaries();
	}

	public float getMedical() {
		return medical;
	}

	public void setMedical(float medical) {
		this.medical = medical;
		calculateSalaries();
	}

	public float getNetSalary() {
		return netSalary;
	}

	public float getGrossSalary() {
		return grossSalary;
	}

	private void calculateSalaries() {

		this.HRA = 0.5f * basicSalary;
		this.PF = 0.12f * basicSalary;
		this.grossSalary = basicSalary + HRA + medical;
		this.netSalary = grossSalary - (PT + PF);
	}

	public void displayEmployeeDetails() {
		System.out.println("Employee Id: " + employeeId+".");
		System.out.println("Employee Name: " + employeeName+".");
		System.out.println("Basic Salary: " + basicSalary+".");
		System.out.println("HRA: " + HRA+".");
		System.out.println("Medical: " + medical+".");
		System.out.println("PF: " + PF+".");
		System.out.println("PT: " + PT+".");
		System.out.println("Gross Salary: " + grossSalary+".");
		System.out.println("Net Salary: " + netSalary+".");
	}

}
