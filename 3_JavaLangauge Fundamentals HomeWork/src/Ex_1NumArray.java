
public class Ex_1NumArray {
	private int[] numbers;

	public void initialize() {
		numbers = new int[10];
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = i * 10;
		}
	}

	public void display() {
		for (int num : numbers) {
			System.out.println(num);
		}
	}
}
