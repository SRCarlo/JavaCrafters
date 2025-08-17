
public class Lab_2_P1_DateMain {

	public static void main(String[] args) {
		Lab_2_P1_Date today = new Lab_2_P1_Date();
		today.printDate();
		System.out.println("-----------------------------");
		today.setDay(1);
		today.setMonth(11);
		today.setYear(2050);
		today.printDate();
	}

}
