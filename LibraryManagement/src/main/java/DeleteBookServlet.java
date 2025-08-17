import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteBookServlet")
public class DeleteBookServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		PrintWriter out = resp.getWriter();

		int bookid = Integer.parseInt(req.getParameter("bookId"));

		if (bookid <= 0) {
			out.println("Invalid book ID.");
			RequestDispatcher rd = req.getRequestDispatcher("/DeleteBook.html");
			rd.forward(req, resp);
			return;
		}

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "hr", "hr");

			String query = "DELETE FROM bookProject WHERE bookId = ?";
			PreparedStatement stmt = conn.prepareStatement(query);
			stmt.setInt(1, bookid);

			int count = stmt.executeUpdate();

			if (count > 0) {
				out.println("Book deleted successfully.");
				RequestDispatcher rd = req.getRequestDispatcher("/DisplayAll.jsp");
				rd.forward(req, resp);
			} else {
				out.println("Book with the given ID not found.");
				RequestDispatcher rd = req.getRequestDispatcher("/DeleteBook.html");
				rd.forward(req, resp);
			}

			stmt.close();
			conn.close();
		} catch (Exception e) {
			out.println("Database error: " + e.getMessage());
			RequestDispatcher rd = req.getRequestDispatcher("/DeleteBook.html");
			rd.forward(req, resp);
		}
	}
}
