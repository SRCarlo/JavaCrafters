
public class Lab_2_P1_Date {
	private int day;
	private int month;
	private int year;

	public Lab_2_P1_Date() {
		day = 01;
		month = 02;
		year = 2009;
	}

	public Lab_2_P1_Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}

	public void setDay(int day) {
		this.day = day;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public void setYear(int year) {
		this.year = year;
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

	public void printDate() {
		System.out.println(getDay() + "/" + getMonth() + "/" + getYear() + ".");
	}

}
