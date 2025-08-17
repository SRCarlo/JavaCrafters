<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<%
	int num = Integer.parseInt(request.getParameter("num"));
	%>
	
	<%!int cube(int num) {
		return num * num * num;
	}%>

	<%="<h1> Cube of " +num +" is : " + cube(num) + "</h1>"%>


</body>
</html>