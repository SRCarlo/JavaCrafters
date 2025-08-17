<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Show</title>
</head>
<body>
	<jsp:useBean id="s1" class="com.demo.bean.Student"></jsp:useBean>
	<%=s1.toString()%>
 

	<jsp:useBean id="s2" class="com.demo.bean.Student">
		<jsp:setProperty property="rollNo" name="s2" value="123" /><br>
		<br>
		<jsp:setProperty property="sName" name="s2" value="AKM" /><br>
		<br>
		<jsp:setProperty property="percentage" name="s2" value="99.99" /><br>
		<br>


		<jsp:getProperty property="rollNo" name="s2" /><br>
		<br>
		<jsp:getProperty property="sName" name="s2" /><br>
		<br>
		<jsp:getProperty property="percentage" name="s2" /><br>
		<br>
	</jsp:useBean>
	<%=s2%>
</body>
</html>