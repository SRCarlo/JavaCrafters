<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP3</title>
</head>
<body>
	<form action="process.jsp">
		Enter number : <input type="number" name="num1" /><br>
		<br> Enter number : <input type="number" name="num2" /><br>
		<br> <input type="submit" value="Division" />
	</form>
<%@include file="info.jsp" %>
</body>
</html>