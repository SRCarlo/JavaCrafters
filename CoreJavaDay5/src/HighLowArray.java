
public class HighLowArray {
	int[] numbers;

	public HighLowArray(int[] numbers) {
		this.numbers = numbers;
	}

	public int findHighest() {
		int high = numbers[0];
		for (int num : numbers) {
			if (num > high) {
				high = num;
			}
		}
		return high;
	}

	public int[] getNumbers() {
		return numbers;
	}

	public void setNumbers(int[] numbers) {
		this.numbers = numbers;
	}

	public int findLowest() {
		int low = numbers[0];
		for (int num : numbers) {
			if (num < low) {
				low = num;
			}
		}
		return low;
	}

	public String toString() {
		return "*Highest Number From Array: " + findHighest() + "\n*Lowest Number From Array: " + findLowest() + ".";
	}
}
