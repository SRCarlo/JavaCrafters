
public class JDBCDEMO11_Tracsaction {

	private int accountId;
//	private String accountHolder;
	private double balance;

	public JDBCDEMO11_Tracsaction(int accountId, String accountHolder, double balance) {
		this.accountId = accountId;
//		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Deposited " + amount + ". New balance: " + balance);
		} else {
			System.out.println("Invalid deposit amount.");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0) {
			if (amount <= balance) {
				balance -= amount;
				System.out.println("Withdrew " + amount + ". New balance: " + balance);
			} else {
				System.out.println("Insufficient funds. Available balance: " + balance);
			}
		} else {
			System.out.println("Invalid withdraw amount.");
		}
	}

	public double getBalance() {
		return balance;
	}

	public void displayAccountInfo() {
		System.out.println("Account ID: " + accountId);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		JDBCDEMO11_Tracsaction account = new JDBCDEMO11_Tracsaction(1, "Cyber", 100000.00);

		account.displayAccountInfo();

		account.deposit(5000.00);

		account.withdraw(3000.00);

		account.withdraw(15000.00);

	}

}
