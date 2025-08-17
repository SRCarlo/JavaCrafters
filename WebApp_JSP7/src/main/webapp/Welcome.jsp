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
	String user = ((com.demo.bean7.LoginBean) request.getAttribute("lb1")).getUser();
	%>
	Welcome
	<%=user%>

</body>
</html>