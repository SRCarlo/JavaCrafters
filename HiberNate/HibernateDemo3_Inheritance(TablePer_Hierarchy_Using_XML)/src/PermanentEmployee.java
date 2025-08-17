
public class PermanentEmployee extends Employee {
	String desgination;
	String department;

	public PermanentEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PermanentEmployee(int eid, String ename, int esal) {
		super(eid, ename, esal);
		// TODO Auto-generated constructor stub
	}

	public PermanentEmployee(int eid, String ename, int esal, String desgination, String department) {
		super(eid, ename, esal);
		this.desgination = desgination;
		this.department = department;
	}

	public String getDesgination() {
		return desgination;
	}

	public void setDesgination(String desgination) {
		this.desgination = desgination;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "PermanentEmployee [desgination=" + desgination + ", department=" + department + "]";
	}

}
