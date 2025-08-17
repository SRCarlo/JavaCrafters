<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<h1>home.jsp</h1>
	<h2>Demo EL</h2>
	<h1>${"Demo for EL" }
		<br> ${4*5}
	</h1>



	<h1>...Welcome to Home Page...</h1>
	<%
	session.setAttribute("user", "seed");
	%>
	<a href="index.jsp">Visit Here </a>

</body>
</html>