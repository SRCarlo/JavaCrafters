package com.demo1;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class CheckNumber extends HttpServlet {

	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String action = request.getParameter("action");
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		if (action == null || action.isEmpty()) {
			out.println("<h1>Error: Action is missing.</h1>");
			return;
		}

		int num;
		try {
			num = Integer.parseInt(request.getParameter("number"));
		} catch (NumberFormatException e) {
			out.println("<h1>Error: Invalid number.</h1>");
			return;
		}

		switch (action) {
		case "factorial":
			int fact = 1;
			for (int i = 1; i <= num; i++) {
				fact *= i;
			}
			out.println("<h1>Factorial of " + num + " is : " + fact + "</h1>");
			break;

		case "armstrong":
			int original = num, sum = 0;
			while (num > 0) {
				int digit = num % 10;
				sum += digit * digit * digit;
				num /= 10;
			}
			out.println("<h1>" + original + " is "
					+ (original == sum ? "an Armstrong number." : "not an Armstrong number.") + "</h1>");
			break;

		case "prime":
			boolean isPrime = num > 1;
			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					isPrime = false;
					break;
				}
			}
			out.println("<h1>" + num + " is " + (isPrime ? "a prime number." : "not a prime number.") + "</h1>");
			break;

		case "evenodd":
			out.println("<h1>" + num + " is " + (num % 2 == 0 ? "even." : "odd.") + "</h1>");
			break;

		default:
			out.println("<h1>Error: Invalid action.</h1>");
			break;
		}
	}
}
