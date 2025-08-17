<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP HELLO</title>
</head>
<body>
	<%
	out.println("<h1>Hello World....!</h1>");
	%>
	<%="<h1> Welcome to JSP</h1>"%>

	Current Time :
	<%=java.util.Calendar.getInstance().getTime()%>


</body>
</html>