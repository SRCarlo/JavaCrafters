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
	if (request.getParameter("msg") != null) {
	%>
	<h3 style="color: red"><%=request.getParameter("msg")%></h3>
	<%
	}
	%>


	<form action="Validate.jsp">
		UserName : <input type='text' name='user' /><br> <br>
		Password : <input type='password' name='pass' /><br> <br> <input
			type='submit' value='Login' />



	</form>

</body>
</html>