<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP</title>
</head>
<body>

	<%!int number1, number2, result;%>

	<%
	number1 = Integer.parseInt(request.getParameter("num1"));
	number2 = Integer.parseInt(request.getParameter("num2"));

	result = number1 / number2;
	out.println("<h1> Division of Number is : " + result + ".</h1>");
	%>




</body>
</html>