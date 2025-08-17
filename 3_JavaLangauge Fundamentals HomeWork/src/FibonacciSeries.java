
public class FibonacciSeries {
	private int num, temp1 = 0, temp2 = 1;

	public FibonacciSeries(int num) {
		this.num = num;
	}

	public FibonacciSeries() {

	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public void Fibo() {
		System.out.print("FibonacciSeries till " + num + " th Term is : ");
		for (int i = 0; i < num; i++) {
			System.out.print(temp1 + " ");
			int swap = temp1 + temp2;
			temp1 = temp2;
			temp2 = swap;

		}
		System.out.println(".");
	}

}
