
public class Ex1_CubeCalculatorMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Ex1_CubeCalculator cubeCalculator = (number) -> {
			System.out.println("Cube of " + number + " is " + (number * number * number) + ".");
		};

		cubeCalculator.calculate(3);
		System.out.println("------------");
		cubeCalculator.calculate(4);
		System.out.println("------------");
		cubeCalculator.calculate(5);
		System.out.println("------------");
	}
}
