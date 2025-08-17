
public class MyDate {
	private int day,month,year;
	
	public void initDate(int d,int m,int y) {
		day = d;
		month = m;
		year = y;
	}
	public void displayDate() {
		System.out.println("Date is :" +day+"/"+month+"/"+year+".");
	}
	
}
