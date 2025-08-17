<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Add</title>
</head>
<body>
	<%
	int number1 = Integer.parseInt(request.getParameter("num1"));
	int number2 = Integer.parseInt(request.getParameter("num2"));

	int result = number1 + number2;

	out.println("<h1> Addition  of " + number1 + " and " + number2 + " is : " + result + ".</h1>");
	%>

</body>
</html>