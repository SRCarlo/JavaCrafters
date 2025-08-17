
public class Lab_1_P1_MyDateMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Lab_1_P1_MyDate date = new Lab_1_P1_MyDate();
		date.displayDate();
		System.out.println("-----------------------------");
		
		Lab_1_P1_MyDate date1 = new Lab_1_P1_MyDate(27,10,2001);
		date1.displayDate();
		System.out.println("-----------------------------");
		
		date1.setDay(2);
		date1.setMonth(2);
		date1.setYear(2002);
		date1.displayDate();
		

	}

}
