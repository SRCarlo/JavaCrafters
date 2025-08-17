
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "Emp101T")
/*
 * @AttributeOverrides({
 * 
 * @AttributeOverride(name = "ename", column = @Column(name = "ename")),
 * 
 * @AttributeOverride(name = "esal", column = @Column(name = "esal")) })
 */
public class TempEmployee extends Employee {
	@Column(name = "workingDays", length = 10)
	int workingDays;

	@Column(name = "contractorName", length = 20)
	String contractorName;

	public TempEmployee() {
		super();
	}

	public TempEmployee(int eid, String ename, int esal) {
		super(eid, ename, esal);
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
