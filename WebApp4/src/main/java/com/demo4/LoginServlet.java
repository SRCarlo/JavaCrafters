package com.demo4;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
@SuppressWarnings("serial")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws IOException, ServletException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		@SuppressWarnings("unused")
		String name = request.getParameter("username");
		String pass = request.getParameter("userpass");

		if (pass.equals("seed") && (name.equals("seed"))) {
			RequestDispatcher rd = request.getRequestDispatcher("WelcomeServlet2");
			rd.forward(request, response);

		} else {
			out.print("Sorry UserName And PassWord Is not Match....................");
			RequestDispatcher rd = request.getRequestDispatcher("/NewFile.html");
			rd.include(request, response);
		}
	}

}
