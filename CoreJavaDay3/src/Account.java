
public class Account {
	private int accNo;
	private String ownerName;
	private float balance;

	public Account() {
		accNo = 101;
		ownerName = "Cyberia";
		balance = 999000f;
	}

	public Account(int accNo, String ownerName, float balance) {
		this.accNo = accNo;
		this.ownerName = ownerName;
		this.balance = balance;
	}

	public void setaccNo(int accNo) {
		this.accNo = accNo;
	}

	public void setownerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public void setbalance(float balance) {
		this.balance = balance;
	}

	public int getaccNo() {
		return accNo;
	}

	public String getownerName() {
		return ownerName;
	}

	public float getbalance() {
		return balance;
	}

	public void displayAccount() {
		System.out.println("Account No:" + accNo + ".");
		System.out.println("Account Holder Name:" + ownerName + ".");
		System.out.println("Account Balance:" + balance + ".");
	}

}
