import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		String validUsername = "seed";
		String validPassword = "seed";

		if (username.equals(validUsername) && password.equals(validPassword)) {
			request.getSession().setAttribute("username", username);
			response.sendRedirect("home.html");
		} else {
			response.sendRedirect("login.html");
		}
	}
}
