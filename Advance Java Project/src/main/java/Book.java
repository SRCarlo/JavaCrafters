public class Book {
	private int bookId;
	private String bookName;
	private int price;
	private int quantity;

	public Book(int bookId, String bookName, int price, int quantity) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.price = price;
		this.quantity = quantity;
	}

	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public int getPrice() {
		return price;
	}

	public int getQuantity() {
		return quantity;
	}
}
