package com.demo.finance;

public class Account {
	private int accNo;
	private String accholderName;
	private int balance;

	public Account() {
		accNo = 999;
		accholderName = "Joker";
		balance = 8888888;

	}

	public Account(int accNo, String accholderName, int balance) {
		this.accNo = accNo;
		this.accholderName = accholderName;
		this.balance = balance;
	}

	public int getAccNo() {
		return accNo;
	}

	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}

	public String getAccholderName() {
		return accholderName;
	}

	public void setAccholderName(String accholderName) {
		this.accholderName = accholderName;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "Account Details......... \n\tAccount Number is " + accNo + "." + "\n\tAccount Holder Name is "
				+ accholderName + "." + "\n\tBalance is " + balance + ".";
	}

}
