
public class Lab_1_P1_MyDate {
	private int day, month, year;

	public Lab_1_P1_MyDate() {
		day = 11;
		month = 12;
		year = 2013;

	}

	public Lab_1_P1_MyDate(int day, int month, int year) {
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

	public void displayDate() {
		System.out.println(day + "/" + month + "/" + year + ".");
	}

}
