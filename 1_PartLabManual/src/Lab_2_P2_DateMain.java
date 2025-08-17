
public class Lab_2_P2_DateMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lab_2_P2_Date defaultDate = new Lab_2_P2_Date();
		System.out.println("Date using no-argument constructor:");
		defaultDate.printDate();
		System.out.println("----------------------------------------------");

		Lab_2_P2_Date customDate = new Lab_2_P2_Date(1, 10, 2024);
		System.out.println("Date using parameterized constructor:");
		customDate.printDate();
		System.out.println("----------------------------------------------");

		defaultDate.setDay(15);
		defaultDate.setMonth(5);
		defaultDate.setYear(2023);
		System.out.println("Modified Date after using setter methods:");
		defaultDate.printDate();

	}

}
