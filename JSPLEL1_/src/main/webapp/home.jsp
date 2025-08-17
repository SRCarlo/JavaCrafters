<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Home</title>
</head>
<body>
	<h2>home.jsp</h2>
	<h3>USING El</h3>
	<h2>Welcome ${param.user }</h2>

	<h3>Using JSTL</h3>
	<c:set var="user1" value="${param.user }"></c:set>
	<h2>Welcome ${param.user }</h2>
	Welcome
	<c:out value="${user1 }"></c:out>
	<br>
	<br>


	<h3>Using If</h3>
	<c:if test="${user1== 'seed' }">
     	IF Welcome <c:out value="${user1}">
		</c:out>
	</c:if>


	<h3>Using Choose</h3>
	<br>
	<c:choose>
		<c:when test="${user1=='seed'}">
	CHOOSE Welcome <c:out value="${user1}"></c:out>
		</c:when>
		<c:otherwise> Not a Valid User </c:otherwise>
	</c:choose>







</body>
</html>