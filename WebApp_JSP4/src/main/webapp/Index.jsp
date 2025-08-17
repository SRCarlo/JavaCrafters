
<%@page import="java.util.Date"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>JSP</title>
</head>
<body>
	<h3>Index.jsp</h3>

	<h2><%=new Date()%></h2>
<form action="Login.jsp">
		Enter Name : <input type="text" placeholder="UserName" name="user" />
		<br>
		<br> Enter Password : <input type="password" placeholder="Password" name="pass" />
		<br>
		<br> <input type="submit" value="Enter" />


	</form>



</body>
</html>