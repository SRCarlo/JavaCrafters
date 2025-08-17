
public class MyDate {
	private int day,month,year;
	//Default Constructor
	public MyDate() {
		day = 11;
		month = 12;
		year = 2013;
		
	}
	// Parameterized Constructor
	public MyDate(int d, int m, int y) {
		day = d;
		month = m;
		year = y;
	}
	
	
	public void setDay(int d) {
		day = d;
	}
	public void setMonth(int m) {
		month = m;
	}
	public void setYear(int y) {
		year = y;
	}
	public int getDay() {
		return day;
	}
	public int getMonth() {
		return month;
	}
	public int getYear() {
		return year;
	}
	public void displayDate() {
		System.out.println(day+"/"+month+"/"+year+".");
	}
	
}
 