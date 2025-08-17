
public class OddEven {
	private int n1;

	public OddEven() {

	}

	public OddEven(int n1) {
		this.n1 = n1;
	}

	public int getN1() {
		return n1;
	}

	public void setN1(int n1) {
		this.n1 = n1;
	}

	public void Check() {
		if (n1 % 2 == 0) {
			System.out.println("Number is Even.");
		} else {
			System.out.println("Number id Odd.");
		}
	}

}
