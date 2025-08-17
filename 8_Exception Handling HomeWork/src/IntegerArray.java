
public class IntegerArray {
	private int[] numbers;

	public IntegerArray(int size) {
		numbers = new int[size];
	}

	public void setValue(int index, int value) {
		if (index < 0 || index >= numbers.length) {
			throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
		}
		numbers[index] = value;
	}

	public int getValue(int index) {
		return numbers[index];
	}

	public int[] getAllValues() {
		return numbers;
	}
}
