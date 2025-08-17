
import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SearchPage extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String searchHere = request.getParameter("search");
		
//		String ghe = URLEncoder.encode(searchHere, "UTF-8");
		
		String Url = "https://www.google.com/search?q=" + searchHere;
		response.sendRedirect(Url);

	}

}
