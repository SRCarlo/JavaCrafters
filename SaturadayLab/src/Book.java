
public class Book {
	private String bookName, autherName;
	private int bookPrice;

	public Book() {
		bookName = "The Show Must Go On";
		bookPrice = 9999;
		autherName = "Koenigsegg";
	}

	public Book(String bookName, int bookPrice, String autherName) {
		this.bookName = bookName;
		this.bookPrice = bookPrice;
		this.autherName = autherName;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAutherName() {
		return autherName;
	}

	public void setAutherName(String autherName) {
		this.autherName = autherName;
	}

	public int getBookPrice() {
		return bookPrice;
	}

	public void setBookPrice(int bookPrice) {
		this.bookPrice = bookPrice;
	}

	public void Display() {
		System.out.println("Book Name : " +bookName+".");
		System.out.println("Book Auther Name : "+autherName+".");
		System.out.println("Book Price : "+bookPrice+".");
	}

	@Override
	public String toString() {
		return "Book [BookName=" + bookName + ", AutherName=" + autherName + ", BookPrice=" + bookPrice + "]";
	}

}
