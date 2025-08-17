package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.demo.bean.LoginBean;
import com.demo.service.LoginService;
import com.demo.service.LoginServiceImpl;

//@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginServlet() {
		super();
	}

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String user = request.getParameter("user");
		String password = request.getParameter("pass");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		RequestDispatcher rd;

		LoginService ls = new LoginServiceImpl();
		LoginBean lb = ls.validateUser(user, password);

		if (lb != null) {
			if (lb.getRole().equals("user")) {
				rd = request.getRequestDispatcher("UserServlet");
				rd.forward(request, response);
			} else {
				rd = request.getRequestDispatcher("AdminServlet");
				rd.forward(request, response);
			}
		} else {
			out.println("<h2 style='color:red'> Wrong Username or Password....</h2>");
			rd = request.getRequestDispatcher("Login.html");
			rd.include(request, response);
		}
	}
}
