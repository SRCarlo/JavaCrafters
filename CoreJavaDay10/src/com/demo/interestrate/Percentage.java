package com.demo.interestrate;

public class Percentage {
	
	public static double interest_rate;

	static {
		interest_rate = 7.9;
	}

	public void display() {
		System.out.println("Interest Rate is " + interest_rate + ".");
	}

}
