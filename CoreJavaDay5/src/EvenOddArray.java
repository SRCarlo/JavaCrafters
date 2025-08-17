
public class EvenOddArray {
	int[] number;

	public EvenOddArray(int[] number) {
		this.number = number;
	}

	public String countEvenOdd() {
		int evenCount = 0, oddCount = 0;
		for (int num : number) {
			if (num % 2 == 0) {
				evenCount++;
			} else {
				oddCount++;
			}
		}
		return "*Even number Count in Array : " + evenCount + "." + "\n*Odd number Count in Array : " + oddCount + ".";
	}

	public int[] getNumber() {
		return number;
	}

	public void setNumber(int[] number) {
		this.number = number;
	}

	public String toString() {
		return countEvenOdd();
	}
}
