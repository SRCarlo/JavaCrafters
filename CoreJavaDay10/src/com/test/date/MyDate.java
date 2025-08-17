package com.test.date;

public class MyDate {
	private int day, month, year;

	public MyDate() {
		day = 29;
		month = 02;
		year = 2026;
	}

	public MyDate(int day, int month, int year) {

		this.day = day;
		this.month = month;
		this.year = year;
	}

	public void display() {
		System.out.println("Date is..........");
		System.out.println("\nDay is " + day + ".");
		System.out.println("\nMonth is " + month + ".");
		System.out.println("\nYear is " + year + ".");
	}

	@Override
	public String toString() {
		return "MyDate Day = " + day + "\nMonth = " + month + "\nYear = " + year + ".";
	}

}
