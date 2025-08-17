import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@Entity
@Table(name = "Employee107T")
@PrimaryKeyJoinColumn(name = "t_id")
public class TempEmployee extends Employee {
	@Column(name = " WorkingDays", length = 30)
	int workingDays;
	@Column(name = "ContractorName", length = 30)
	String contractorName;

	public TempEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TempEmployee(int eid, String ename, int esal) {
		super(eid, ename, esal);
		// TODO Auto-generated constructor stub
	}

	public TempEmployee(int eid, String ename, int esal, int workingDays, String contractorName) {
		super(eid, ename, esal);
		this.workingDays = workingDays;
		this.contractorName = contractorName;
	}

	public int getWorkingDays() {
		return workingDays;
	}

	public void setWorkingDays(int workingDays) {
		this.workingDays = workingDays;
	}

	public String getContractorName() {
		return contractorName;
	}

	public void setContractorName(String contractorName) {
		this.contractorName = contractorName;
	}

	@Override
	public String toString() {
		return "TempEmployee [workingDays=" + workingDays + ", contractorName=" + contractorName + "]";
	}

}
