
public class MathOperation {
	private int num;

	public MathOperation(int num) {
		this.num = num;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public static int factorial(MathOperation obj) {
		int number = obj.getNum();
		int fact = 1;
		for (int i = 1; i <= number; i++) {
			fact = fact * i;
		}
		return fact;

	}

	@Override
	public String toString() {
		return "MathOperation num is : " + num + ".";
	}

}
