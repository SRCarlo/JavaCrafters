import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Welcome extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String user = request.getParameter("username");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		HttpSession session = request.getSession();
		session.setAttribute("usern", user);

		out.println("<h1> Welcome " + user + "</h1>");
		out.println("<h1> Dear " + user + ", Welcome to Online Shopping</h1>");
		out.println("<p><a href='Product'>View Products</a></p>");
		out.println("<p>Your Session Id is: " + session.getId() + "</p>");
	}
}
