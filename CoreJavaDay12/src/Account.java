
public class Account {
	int accNo;
	String ownerName;
	double balance;

	public Account(int accNo, String ownerName, double balance) {
		this.accNo = accNo;
		this.ownerName = ownerName;
		this.balance = balance;
	}

	public void Withdraw(double amt) throws InsufficientBalanceException {
		if (balance - amt < 1000) {
			throw new InsufficientBalanceException("Insufficient Balance...!\n"
					+ "Your Current Balance is : " + balance + ".");
		} else {
			balance -= amt;
			System.out.println("Withdraw SuccessFully..........!\nRemaning Balance is : " + balance + ".");
		}
	}

	public static void main(String[] args) {
		Account acc = new Account(101, "Naoe", 10000);
		try {
			acc.Withdraw(1000);
		} catch (InsufficientBalanceException e) {
			System.err.println(e);

		}

	}

}
