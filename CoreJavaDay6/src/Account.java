
public class Account {
	private int accNo;
	private String accHolder;
	private MyDate openingDate;

	public Account() {

	}

	public Account(int accNo, String accHolder, MyDate openingDate) {
		this.accNo = accNo;
		this.accHolder = accHolder;
		this.openingDate = openingDate;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getAccHolder() {
		return accHolder;
	}

	public void setAccHolder(String accHolder) {
		this.accHolder = accHolder;
	}

	public MyDate getOpeningDate() {
		return openingDate;
	}

	public void setOpeningDate(MyDate openingDate) {
		this.openingDate = openingDate;
	}

	@Override
	public String toString() {
		return "Account Number is " + accNo + "." + "\n" + "Account Holder Name is " + accHolder + "." + "\n"
				+ "Account Opening Date is " + openingDate;
	}

}
