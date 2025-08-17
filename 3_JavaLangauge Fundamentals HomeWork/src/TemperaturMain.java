import java.util.Scanner;

public class TemperaturMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Enetr Temperature in Celsius : ");
		int cel = sc.nextInt();
		Temperature temp = new Temperature(cel);

		System.out.println(temp.Conveter());

	}

}
