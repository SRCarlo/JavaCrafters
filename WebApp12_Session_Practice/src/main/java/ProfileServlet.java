import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ProfileServlet")
public class ProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        request.getRequestDispatcher("second.html").include(request, response);

        HttpSession session = request.getSession(false);
        if (session != null) {
            String enter = (String) session.getAttribute("enter");
            out.println("<h1>Hello, " + enter + ", Welcome to Profile!</h1>");
        } else {
            out.println("<h1>Please login first to access the profile page.</h1>");
            request.getRequestDispatcher("third.html").include(request, response);
        }
        out.close();
    }
}
