
public class TemporaryEmployee extends Employee {
	int workingDays;
	String contractorName;

	public TemporaryEmployee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public TemporaryEmployee(int eid, String ename, int esal) {
		super(eid, ename, esal);
		// TODO Auto-generated constructor stub
	}

	public TemporaryEmployee(int eid, String ename, int esal, int workingDays, String contractorName) {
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
		return "TemporaryEmployee [workingDays=" + workingDays + ", contractorName=" + contractorName + "]";
	}

}
