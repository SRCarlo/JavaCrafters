package com.test.date.main;

import com.test.date.MyDate;

import java.util.Scanner;

public class MyDateMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyDate m = new MyDate();
		m.display();
		System.out.println("_________________________________________\n");

		MyDate d = new MyDate(30, 12, 2004);
		System.out.println(m);
		System.out.println("____________________________________________________________\n");
		System.out.println(d);

		System.out.println("_____________________________________________________________\n");
		System.out.println("Enter the Date..........");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Day : ");
		int a = sc.nextInt();

		System.out.println("Enter the Month : ");
		int b = sc.nextInt();

		System.out.println("Enter the Year : ");
		int c = sc.nextInt();

		System.out.println("Date is " + a + "/" + b + "/" + c + ".");

	}

}
