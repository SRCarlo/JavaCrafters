
public class Max2FindMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Max2Find max = (a, b) -> {
			if (a > b)
				return a;
			else
				return b;
		};
		int ans = max.max(100, 200);
		System.out.println("Maximum Number is : " + ans + ".");

	}

}
