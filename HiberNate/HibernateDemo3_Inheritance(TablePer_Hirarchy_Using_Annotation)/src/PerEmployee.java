import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "Employee104T")
@DiscriminatorValue("PEmp")
public class PerEmployee extends Employee {
	@Column(name = "Designation",length = 10)
	String designation;
	@Column(name = "Department",length = 10)
	String department;

	public PerEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PerEmployee(int eid, String ename, int esal) {
		super(eid, ename, esal);
		// TODO Auto-generated constructor stub
	}

	public PerEmployee(int eid, String ename, int esal, String designation, String department) {
		super(eid, ename, esal);
		this.designation = designation;
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "PerEmployee [designation=" + designation + ", department=" + department + "]";
	}

}
