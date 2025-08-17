package com.demo.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegistrationServlet() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String firstname = request.getParameter("fname");
		String lastname = request.getParameter("lname");
		String email = request.getParameter("email");
		String phone = request.getParameter("tel");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		out.println("<h2>First Name: " + firstname + "</h2>");
		out.println("<h2>Last Name: " + lastname + "</h2>");
		out.println("<h2>Email: " + email + "</h2>");
		out.println("<h2>Phone: " + phone + "</h2>");
	}
}
