
public class SIClaculatorMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SICalculator cal = new SICalculator();
		System.out.println("Current Simple Interest Calculation :\n");
		cal.display();
		cal.CalculateSI();
		System.out.println("----------------------------------------------------");
		
		SICalculator cal1 = new SICalculator(100000,5);
		System.out.println("Parameterized Simple Interest Calculation :\n");
		cal1.display();
		cal1.CalculateSI();
		System.out.println("----------------------------------------------------");
		
		SICalculator.setrate_Of_Interest(7.0f);
		System.out.println("Updated rate of Interest:\n");
		cal.display();
		cal.CalculateSI();
		System.out.println("----------------------------------------------------");
		
		System.out.println(cal);
	}

}
