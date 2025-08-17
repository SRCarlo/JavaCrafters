package com.seed.library;

import com.seed.library.utility.StoreUtil;
import com.seed.library.utility.PrintUtil;
import com.seed.library.utility.SortUtil;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public class LibraryMain {
	public static void main(String[] args) {
		System.out.println("\n    Library Book Managed System");
		System.out.println();
		Scanner scanner = new Scanner(System.in);
		StoreUtil storeUtil = new StoreUtil();

		int numberOfBooks = 0;
		boolean validInput = false;

		while (!validInput) {
			try {
				System.out.println("Enter the number of books:");
				numberOfBooks = scanner.nextInt();
				if (numberOfBooks <= 0) {
					System.out.println("Number of books must be a positive number. Please try again.");
				} else {
					validInput = true;
				}
			} catch (InputMismatchException e) {
				System.out.println("Invalid input. Please enter a valid integer.");
				scanner.next();
			}
		}
		scanner.nextLine();

		for (int i = 0; i < numberOfBooks; i++) {
			System.out.println("Enter book " + (i + 1) + " details:");

			int id = 0;
			validInput = false;

			while (!validInput) {
				try {
					System.out.print("ID: ");
					id = scanner.nextInt();
					if (id <= 0) {
						System.out.println("ID must be a positive number. Please try again.");
					} else {
						validInput = true;
					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid input. Please enter a valid integer for ID.");
					scanner.next();
				}
			}
			scanner.nextLine();

			System.out.print("Name: ");
			String name = scanner.nextLine();
			if (name.trim().isEmpty()) {
				System.out.println("Name cannot be empty. Please try again.");
				name = scanner.nextLine();
			}

			double price = 0;
			validInput = false;

			while (!validInput) {
				try {
					System.out.print("Price: ");
					price = scanner.nextDouble();
					if (price <= 0) {
						System.out.println("Price must be a positive number. Please try again.");
					} else {
						validInput = true;
					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid input. Please enter a valid price.");
					scanner.next();
				}
			}
			scanner.nextLine();

			int numberOfAuthors = 0;
			validInput = false;

			while (!validInput) {
				try {
					System.out.print("Enter number of authors: ");
					numberOfAuthors = scanner.nextInt();
					if (numberOfAuthors <= 0) {
						System.out.println("Number of authors must be at least 1. Please try again.");
					} else {
						validInput = true;
					}
				} catch (InputMismatchException e) {
					System.out.println("Invalid input. Please enter a valid integer for number of authors.");
					scanner.next();
				}
			}
			scanner.nextLine();

			Set<String> authors = new HashSet<>();
			for (int j = 0; j < numberOfAuthors; j++) {
				System.out.print("Author " + (j + 1) + ": ");
				String author = scanner.nextLine().trim();
				if (!author.isEmpty()) {
					authors.add(author);
				} else {
					System.out.println("Author name cannot be empty. Please enter again.");
					j--;
				}
			}

			Book book = new Book(id, name, authors, price);
			storeUtil.addRecord(book);
		}

		System.out.println("\nAll books:");
		PrintUtil.printRecords(storeUtil);

		SortUtil.sortByName(storeUtil);
		System.out.println("\nBooks sorted by name:");
		PrintUtil.printRecords(storeUtil);

		SortUtil.sortByPrice(storeUtil);
		System.out.println("\nBooks sorted by price:");
		PrintUtil.printRecords(storeUtil);

		scanner.close();
	}
}
