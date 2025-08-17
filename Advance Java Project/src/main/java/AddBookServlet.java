import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
		Connection conn = null;
		PreparedStatement st = null;
		PrintWriter out = resp.getWriter();

		try {

			int bookid = Integer.parseInt(req.getParameter("bookId"));
			String bname = req.getParameter("bookName");
			int price = Integer.parseInt(req.getParameter("price"));
			int quantity = Integer.parseInt(req.getParameter("quantity"));

			System.out.println("bookId: " + bookid);
			System.out.println("bname: " + bname);
			System.out.println("price: " + price);
			System.out.println("quantity: " + quantity);

			if (bname == null || bname.trim().isEmpty()) {
				out.println("Book name cannot be empty.");
				RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
				rd.forward(req, resp);
				return;
			}

			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			conn = DriverManager.getConnection(url, "hr", "hr");

			String query = "insert into bookProject (bookId, bookName, price, quantity) values(?, ?, ?, ?)";
			st = conn.prepareStatement(query);

			st.setInt(1, bookid);
			st.setString(2, bname);
			st.setInt(3, price);
			st.setInt(4, quantity);

			int count = st.executeUpdate();
			resp.setContentType("text/html");

			if (count > 0) {
				out.println("Book inserted successfully");
				RequestDispatcher rd = req.getRequestDispatcher("/DisplayAll.jsp");
				rd.forward(req, resp);
			} else {
				out.println("Something went wrong, please try again.");
				RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
				rd.forward(req, resp);
			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
			out.println("Database error: " + e.getMessage());
			RequestDispatcher rd = req.getRequestDispatcher("/AddBook.html");
			rd.forward(req, resp);
		} finally {

			try {
				if (st != null)
					st.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
}