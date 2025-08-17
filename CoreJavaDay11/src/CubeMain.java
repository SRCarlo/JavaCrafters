
public class CubeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CubeCalculate c = (num) -> {
			int ans = num * num * num;
			System.out.println("Cube of " + num + " is : " + ans + ".");

		};
		c.cube(10);

	}

}
