
public class BookMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Book book = new Book();
		book.Display();
		System.out.println("---------------------------------------------------");

		book.setBookName("Rich Dad Poor Dad");
		book.setAutherName("Ninja");
		book.setBookPrice(999);

		System.out.println("Book Name : " + book.getBookName() + ".");
		System.out.println("Book Auther Name : " + book.getAutherName() + ".");
		System.out.println("Book Price : " + book.getBookPrice() + ".");
		System.out.println("---------------------------------------------------");

	}

}
