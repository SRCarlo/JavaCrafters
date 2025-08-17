
public class FDAccount {

	private static float interestRate;

	static {
		interestRate = 6.0f;
	}

	public FDAccount() {

	}

	public FDAccount(float rate) {
		interestRate = rate;
	}

	public static void setinterestRate(float rate) {
		interestRate = rate;
	}

	public static float getinterrestRate() {
		return interestRate;
	}

	public void displayFD() {
		System.out.println("Interest Rate : " + interestRate + "%.");
	}

	@Override
	public String toString() {
		return " FDAccount-Interest Rate = " + interestRate + "%.";
	}

}
