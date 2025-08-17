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
	String user = request.getParameter("user");
	String password = request.getParameter("pass");

	RequestDispatcher red;
	if (user.equals("SEED") && password.equals("SEED")) {
		red = request.getRequestDispatcher("Welcome.jsp");
		red.forward(request, response);
	} else {
	%>
	<h2 style="color: red">Wrong Username and Password...</h2>
	<%
	red = request.getRequestDispatcher("Index.jsp");
	red.include(request, response);

	}
	%>

</body>
</html>