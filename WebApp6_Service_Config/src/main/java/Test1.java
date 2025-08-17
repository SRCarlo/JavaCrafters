
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Test1
 */
@WebServlet("/Test1")
public class Test1 extends HttpServlet {
	private static final long seralVersionID = 1;
	String mail, phone, copycr;

	public void init(ServletConfig config) throws ServletException {
		mail = config.getInitParameter("mail");
		phone = config.getInitParameter("phone");
		ServletContext sctx = config.getServletContext();
		copycr = sctx.getInitParameter("copyright");

	}

	protected void service(HttpServletRequest request, HttpServletResponse response) throws IOException {
		String user = request.getParameter("user");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<h2> Welcome ----- " + user + "</h2>");
		out.println("<h2> Mail ----- " + mail + "</h2>");
		out.println("<h2> Phone ----- " + phone + "</h2>");
		out.println("<h2> Copyright -----" + copycr + "</h2>");

	}

}
