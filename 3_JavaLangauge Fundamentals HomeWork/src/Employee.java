
public class Employee {
	private int empId;
	private String name;
	private float salary;
	static int empIdCounter = 1000001;

	public Employee() {
		empId = 101;
	}

	public Employee(String name, float salary) {
		empId = empIdCounter++;
		this.name = name;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getSalary() {
		return salary;
	}

	public void setSalary(float salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee Details \n\nempId=" + empId + "\nname=" + name + "\nsalary=" + salary + ".";
	}

}
