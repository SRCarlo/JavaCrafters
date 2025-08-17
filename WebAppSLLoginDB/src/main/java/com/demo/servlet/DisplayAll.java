package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.demo.bean.LoginBean;
import com.demo.dao.DBUtil;
import com.demo.service.LoginService;
import com.demo.service.LoginServiceImpl;

@WebServlet("/DisplayAll")
public class DisplayAll extends HttpServlet {
	private static final long serialVersionUID = 1L;
	Connection conn;
	ServletContext sctx;

	public DisplayAll() {
		super();
	}

	public void init(ServletConfig config) throws ServletException {
		sctx = config.getServletContext();
		conn = DBUtil.getConn(sctx.getInitParameter("driver"), sctx.getInitParameter("url"),
				sctx.getInitParameter("user"), sctx.getInitParameter("password"));
	}

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		LoginService ls = new LoginServiceImpl();
		List<LoginBean> userList = ls.getAllUsers(conn);
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<h1> User Details </h1>");
		out.println("<table border='2'><tr><td>UserName</td><td>Role</td></tr>");
		for (LoginBean lb : userList) {
			out.print("<tr><td>" + lb.getUsername() + "</td><td>" + lb.getRole() + "</td></tr>");
		}
		out.print("</table>");
	}
}
