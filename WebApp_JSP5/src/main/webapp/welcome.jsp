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
	String name = request.getParameter("uname");
	out.println("Welcome " + name);
	session.setAttribute("user", name);

	String id = session.getId();
	out.println("Session Id is : " + id);
	%>
	<a href="getattri.jsp">Second JSP Page</a>


</body>
</html>