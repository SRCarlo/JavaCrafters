import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String userName = request.getParameter("username");
        String passWord = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        request.getRequestDispatcher("second.html").include(request, response);

        if ("SEED@123".equals(passWord)) {
            out.println("<h1>Welcome, " + userName + "</h1>");
            HttpSession session = request.getSession();
            session.setAttribute("enter", userName);
        } else {
            out.println("<h1>Sorry, Username and Password do not match. Please try again.</h1>");
            request.getRequestDispatcher("third.html").include(request, response);
        }
    }
}
