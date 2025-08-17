package com.seed.library.utility;

import java.util.ArrayList;
import java.util.List;

import com.seed.library.Book;

public class StoreUtil {
	private List<Book> records;

	public StoreUtil() {
		records = new ArrayList<>();
	}

	public void addRecord(Book book) {
		records.add(book);
	}

	public List<Book> getRecords() {
		return records;
	}

	public int getNoOfRecords() {
		return records.size();
	}
}
