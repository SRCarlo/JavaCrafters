import java.util.ArrayList;

public class Library {
    private ArrayList<Book> bookList = new ArrayList<>();

    public void addBook(Book bobj) {
        bookList.add(bobj);
    }

    public boolean isEmpty() {
        return bookList.isEmpty();
    }

    public ArrayList<Book> viewAllBooks() {
        return bookList;
    }

    public ArrayList<Book> viewBooksByAuthor(String author) {
        ArrayList<Book> booksByAuthor = new ArrayList<>();
        for (Book b : bookList) {
            if (b.getAuthorName().equalsIgnoreCase(author)) {
                booksByAuthor.add(b);
            }
        }

        if (booksByAuthor.isEmpty()) {
            System.out.println("The list is empty");
        }
        return booksByAuthor;
    }

    public int countBooks(String bname) {
        int count = 0;
        for (Book b : bookList) {
            if (b.getBookName().equalsIgnoreCase(bname)) {
                count++;
            }
        }
        return count;
    }
}
