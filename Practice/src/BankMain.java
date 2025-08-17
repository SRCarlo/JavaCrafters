
public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		SavingAccount savingAcc = new SavingAccount(101, "Naoe", 5000.0f);
		FixedDepositAccount fixedDepositAcc = new FixedDepositAccount(102, "CyberiA", 10000.0f, 5);

		savingAcc.print();
		System.out.println("_________________________\n");
		fixedDepositAcc.print();
	}
}
