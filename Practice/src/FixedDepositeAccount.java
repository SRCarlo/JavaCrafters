
class FixedDepositAccount extends Account {
	private float amount;
	private int duration;

	public FixedDepositAccount(int accno, String name, float amount, int duration) {
		super(accno, name);
		this.amount = amount;
		this.duration = duration;
	}

	@Override
	public void print() {
		super.print();
		System.out.println("Amount : " + amount + ".");
		System.out.println("Duration : " + duration + ".");
	}
}
