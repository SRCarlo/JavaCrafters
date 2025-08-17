<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<h1>Validate.jsp</h1>

	<jsp:useBean id="Lb" class="com.demo.bean7.LoginBean"></jsp:useBean>
	<jsp:setProperty property="*" name="Lb" />

	<%
	if (Lb.validateUser()) {
		request.setAttribute("lb1", Lb);
	%>
	<jsp:forward page="Welcome.jsp"></jsp:forward>
	<%
	}
	else{
		%>
		<jsp:include page="index.jsp">
		<jsp:param value="Wrong Id Or Password" name="msg"/>
		</jsp:include><%} %>
	

</body>
</html>