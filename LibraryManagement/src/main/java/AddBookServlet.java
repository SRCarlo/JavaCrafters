import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AddBookServlet")
public class AddBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();

		String bname = req.getParameter("bookName");
		int bookid = Integer.parseInt(req.getParameter("bookId"));
		int price = Integer.parseInt(req.getParameter("price"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));

		if (bname == null || bname.isEmpty()) {
			out.println("Book name cannot be empty.");
			RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
			rd.forward(req, resp);
			return;
		}

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "hr", "hr");

			String query = "INSERT INTO bookProject (bookId, bookName, price, quantity) VALUES (" + bookid + ", '"
					+ bname + "', " + price + ", " + quantity + ")";
			Statement stmt = conn.createStatement();
			int count = stmt.executeUpdate(query);

			if (count > 0) {
				out.println("Book inserted successfully.");
				RequestDispatcher rd = req.getRequestDispatcher("/DisplayAll.jsp");
				rd.forward(req, resp);
			} else {
				out.println("Something went wrong. Please try again.");
				RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
				rd.forward(req, resp);
			}

			stmt.close();
			conn.close();
		} catch (Exception e) {
			out.println("Database error: " + e.getMessage());
			RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
			rd.forward(req, resp);
		}
	}
}
