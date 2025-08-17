import java.util.Scanner;

public class OddEvenMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.print ("Enter the Number to Checked The Odd Or Even : ");
		int num = sc.nextInt();
		OddEven oe = new OddEven(num);
		oe.Check();

	}

}
