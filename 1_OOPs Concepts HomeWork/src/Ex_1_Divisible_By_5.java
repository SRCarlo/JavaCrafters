
public class Ex_1_Divisible_By_5 {
	private int num;

	public Ex_1_Divisible_By_5(int num) {
		this.num = num;

	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	@Override
	public String toString() {
		return "Ex_1_Divisible_By_5 [num=" + num + "]";
	}

	public void CheckDiv(int num) {
		if (num % 5 == 0) {
			System.out.println(+num + " is Divisible By 5.");
		} else {
			System.out.println(+num + " is Not Divisible By 5.");
		}

	}

}
