package com.demo.finance;

import static com.demo.interestrate.Percentage.interest_rate;

public class FDAccount {
	private int accNo;
	private String name;
	private double time_period;
	private double amount;

	public FDAccount() {

	}

	public FDAccount(int accNo, String name, double time_period, double amount) {
		this.accNo = accNo;
		this.name = name;
		this.time_period = time_period;
		this.amount = amount;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getTime_period() {
		return time_period;
	}

	public void setTime_period(double time_period) {
		this.time_period = time_period;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void calculation() {
		double SI = (amount * interest_rate * time_period) / 100;
		System.out.println("Simple Interest is " + SI + ".");
	}

	@Override
	public String toString() {
		return "FDAccount Details...... \n\nAccount Number is " + accNo + "." + "\nName is " + name + "." + "\nTime Period is "
				+ time_period + "." + "\nAmount is " + amount + ".";
	}

}
