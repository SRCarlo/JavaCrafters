package com.demo.finance;

public class FDAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FDAccount acc = new FDAccount(101, "Naoe", 10, 290000);

		System.out.println(acc);
		System.out.println();
		acc.calculation();

	}

}
