
public class Employee implements Comparable<Employee> {
	private int EmpId;
	private String Name;
	private double Salary;

	public Employee() {
		EmpId = 101;
		Name = "Cyberster";
		Salary = 999999;

	}

	public Employee(int empId, String name, double salary) {
		EmpId = empId;
		Name = name;
		Salary = salary;
	}

	

	@Override
	public String toString() {
		return "Employee [EmpId=" + EmpId + ", Name=" + Name + ", Salary=" + Salary + "]";
	}

	public int getEmpId() {
		return EmpId;
	}

	public void setEmpId(int empId) {
		EmpId = empId;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public double getSalary() {
		return Salary;
	}

	public void setSalary(double salary) {
		Salary = salary;
	}

	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		if (this.EmpId > o.EmpId)
			return 1;
		else if (this.EmpId < o.EmpId)
			return -1;
		else
			return 0;
	}

}
