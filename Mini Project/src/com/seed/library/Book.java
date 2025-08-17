package com.seed.library;

import java.util.HashSet;
import java.util.Set;

public class Book {
	private int id;
	private String name;
	private Set<String> authors;
	private double price;

	public Book(int id, String name, Set<String> authors, double price) {
		this.id = id;
		this.name = name;
		this.authors = new HashSet<>(authors);
		this.price = price;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Set<String> getAuthors() {
		return authors;
	}

	public double getPrice() {
		return price;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAuthors(Set<String> authors) {
		this.authors = new HashSet<>(authors);
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Book Details \n{Book id is : " + id + "\t\t\n" + " Book Name is : " + name + "\t\t\n"
				+ " Book Authors Name is : " + authors + "\t\t\n" + " Book Price is : " + price + "}\n";
	}

}
