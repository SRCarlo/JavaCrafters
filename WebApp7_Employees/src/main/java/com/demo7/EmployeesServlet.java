package com.demo7;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EmployeesServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	String companyName, Dept, Salary;

	public EmployeesServlet() {
		super();

	}

	public void init(ServletConfig config) throws ServletException {
		Dept = config.getInitParameter("Dept");
		Salary = config.getInitParameter("salary");
		ServletContext com = config.getServletContext();
		companyName = com.getInitParameter("Company");

	}

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String empName = request.getParameter("empName");
		String empId = request.getParameter("empId");
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		out.println("<h1> Employee Name : " + empName + ".</h1>");
		out.println("<h1> Employee Id : " + empId + ".</h1>");
		out.println("<h1> Company Name : " + companyName + ".</h1>");
		out.println("<h1> Department  Name : " + Dept + ".</h1>");
		out.println("<h1> Employee Salary : " + Salary + ".</h1>");

	}

}
