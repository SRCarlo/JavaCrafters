
public class Calculate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MathOperation obj = new MathOperation(5);

		int ans = MathOperation.factorial(obj);
		
//		System.out.println(obj);

		System.out.println("Factorial of " + obj.getNum() + " is : " + ans + ".");

	}

}
