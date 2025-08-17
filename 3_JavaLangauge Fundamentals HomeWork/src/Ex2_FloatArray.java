
public class Ex2_FloatArray {
	private Float[] numbers;

	public void initialize() {
		numbers = new Float[5];
		for (int i = 0; i < numbers.length; i++) {
			numbers[i] = i * 1.5f;
		}
	}

	public void display() {
		for (Float num : numbers) {
			System.out.println(num);
		}
	}
}
