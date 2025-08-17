package com.seed.library.utility;

import com.seed.library.Book;

public class PrintUtil {
	public static void printRecords(StoreUtil storeUtil) {
		for (Book book : storeUtil.getRecords()) {
			System.out.println(book);
		}
	}
}
