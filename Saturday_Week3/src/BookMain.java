import java.util.Scanner;

public class BookMain {
	public static void main(String[] args) {
		Library library = new Library();
		Scanner sc = new Scanner(System.in);

		library.addBook(new Book(201, "The White Tiger", "Aravind Adiga"));
		library.addBook(new Book(202, "A Suitable Boy", "Vikram Seth"));
		library.addBook(new Book(203, "Midnight's Children", "Salman Rushdie"));
		library.addBook(new Book(204, "The God of Small Things", "Arundhati Roy"));
		library.addBook(new Book(205, "Interpreter of Maladies", "Jhumpa Lahiri"));

		boolean exit = false;

		while (!exit) {
			System.out.println("\nLibrary Management System");
			System.out.println("1. Add a Book");
			System.out.println("2. View All Books");
			System.out.println("3. View Books by Author");
			System.out.println("4. Count Books by Name");
			System.out.println("5. Check if Library is Empty");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine(); 

			switch (choice) {
			case 1:
				System.out.print("Enter ISBN Number: ");
				int isbn = sc.nextInt();
				sc.nextLine(); 
				System.out.print("Enter Book Name: ");
				String bookName = sc.nextLine();
				System.out.print("Enter Author Name: ");
				String authorName = sc.nextLine();
				library.addBook(new Book(isbn, bookName, authorName));
				System.out.println("Book added successfully.");
				break;

			case 2:
				System.out.println("All books in the library:");
				for (Book b : library.viewAllBooks()) {
					System.out.println(b);
				}
				break;

			case 3:
				System.out.print("Enter Author Name: ");
				String author = sc.nextLine();
				System.out.println("Books by " + author + ":");
				for (Book b : library.viewBooksByAuthor(author)) {
					System.out.println(b);
				}
				break;

			case 4:
				System.out.print("Enter Book Name: ");
				String bname = sc.nextLine();
				int count = library.countBooks(bname);
				System.out.println("Number of books with the name '" + bname + "': " + count);
				break;

			case 5:
				if (library.isEmpty()) {
					System.out.println("Library is empty.");
				} else {
					System.out.println("Library has books.");
				}
				break;

			case 6:
				exit = true;
				System.out.println("Exiting Library Management System.");
				break;

			default:
				System.out.println("Invalid choice! Please choose a valid option.");
				break;
			}
		}

		sc.close();
	}
}
