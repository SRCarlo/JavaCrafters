
public class Multiplication {
	private int num1,num2,ans;
	public void initValues(int n1,int n2) {
		num1 = n1;
		num2 = n2;
	}
	public void calculationMul() {
		ans = num1 * num2;
	}
	public void display() {
		System.out.println("Multiplication is "+ans+".");
	}

}
