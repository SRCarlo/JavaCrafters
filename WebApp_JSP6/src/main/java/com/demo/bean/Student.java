package com.demo.bean;

public class Student {
	private int rollNo;
	private String sName;
	private double percentage;

	public Student() {
		super();

	}

	public Student(int rollNo, String sName, double percentage) {

		this.rollNo = rollNo;
		this.sName = sName;
		this.percentage = percentage;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getsName() {
		return sName;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

//	@Override
//	public String toString() {
//		return "Student Roll No is : " + rollNo + ", Student Name is : " + sName + " , Student percentage is   : "
//				+ percentage + "%.";
//	}

}
