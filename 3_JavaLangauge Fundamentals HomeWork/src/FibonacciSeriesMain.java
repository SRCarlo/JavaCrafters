import java.util.Scanner;

public class FibonacciSeriesMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enetr the Number to get Fibonacci Series is : ");
		int num = sc.nextInt();
		FibonacciSeries fiboo = new FibonacciSeries(num);
		fiboo.Fibo();

	}

}
