package com.doget_dopost;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdditionServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int number1 = Integer.parseInt(request.getParameter("num1"));
		int number2 = Integer.parseInt(request.getParameter("num2"));

		int result = number1 + number2;

		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println("<h1>Addition of Two Numbers: " + number1 + " and " + number2 + " is : " + result + ".</h1>");
	}
}
