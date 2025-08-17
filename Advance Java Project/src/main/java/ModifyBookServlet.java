
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ModifyBookServlet")
public class ModifyBookServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int bookId = Integer.parseInt(request.getParameter("book_id"));
		String bookName = request.getParameter("book_name");
		int price = Integer.parseInt(request.getParameter("price"));
		int quantity = Integer.parseInt(request.getParameter("quantity"));

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			String url = "jdbc:oracle:thin:@localhost:1521:orcl";
			Connection conn = DriverManager.getConnection(url, "hr", "hr");
			String query = "UPDATE BOOK1 SET book_name = ?, price = ?, quantity = ? WHERE book_id = ?";
			PreparedStatement stmt = conn.prepareStatement(query);
			stmt.setString(1, bookName);
			stmt.setInt(2, price);
			stmt.setInt(3, quantity);
			stmt.setInt(4, bookId);

			int rowsUpdated = stmt.executeUpdate();
			if (rowsUpdated > 0) {
				response.sendRedirect("home.html");
			} else {
				response.sendRedirect("modifyBook.html");
			}
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

}
