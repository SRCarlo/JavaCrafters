
public class Ex_2_Leap_Year {
	private int year;

	public Ex_2_Leap_Year(int year) {
		this.year = year;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	@Override
	public String toString() {
		return "Ex_2_Leap_Year [year=" + year + "]";
	}

	public void CheckLeapYear(int year) {
		if (year % 400 == 0) {
			System.out.println("The " + year + "is the Leap Year.");
		} else if (year % 100 == 0) {
			System.out.println("The " + year + "is not the Leap Year.");
		} else if (year % 4 == 0) {
			System.out.println("The " + year + "is the Leap Year.");
		} else {
			System.out.println("The " + year + "is not the Leap Year.");
		}
	}
}
