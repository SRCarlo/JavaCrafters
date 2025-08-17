
public class Ex_5_Prime {
	private int number;

	public Ex_5_Prime(int number) {
		this.number = number;
	}

	public int getNumber() {
		return number;
	}

	public void setNumber(int number) {
		this.number = number;
	}

	@Override
	public String toString() {
		return "Ex_5_Prime [number=" + number + "]";
	}

	public void CheckPrimeNumber(int number) {
		int temp = 0;
		for (int i = 0; i < number; i++) {
			if (number % i == 0) {
				temp = 1;
				break;
			}
			if (temp == 1) {
				System.out.println("The " + number + "is not the Prime Number.");
			} else {
				System.out.println("The " + number + "is the Prime Number.");
			}

		}
	}
}
