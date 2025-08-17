
class SavingAccount extends Account {
	private float balance;

	public SavingAccount(int accno, String name, float balance) {
		super(accno, name);
		this.balance = balance;
	}

	@Override
	public void print() {
		super.print();
		System.out.println("Balance : " + balance + ".");
	}
}
