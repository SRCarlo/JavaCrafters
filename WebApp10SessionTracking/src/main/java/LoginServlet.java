import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String user = request.getParameter("username");
		String pass = request.getParameter("password");

		response.setContentType("text/html");
		RequestDispatcher red;

		if (user.equals("Ninja") && pass.equals("Ninja")) {
			red = request.getRequestDispatcher("WelcomeServlet");
			red.forward(request, response);
		} else {
			red = request.getRequestDispatcher("login.html");
			red.include(request, response);
		}
	}
}
