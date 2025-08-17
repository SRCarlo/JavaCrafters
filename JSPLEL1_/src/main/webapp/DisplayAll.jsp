<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>

<%@taglib prefix="s" uri="http://java.sun.com/jsp/jstl/sql"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Display</title>
</head>
<body>
	<h3>DisplayAll.jsp</h3>

	<s:setDataSource driver="oracle.jdbc.driver.OracleDriver"
		url="jdbc:oracle:thin:@localhost:1521:orcl" user="hr" password="hr"
		var="conn" />

	<s:query var="rs" dataSource="${conn }">
	select * from Books
	</s:query>

	<table border="3">
		<tr>
			<th>BOOK_ID</th>
			<th>BOOK_NAME</th>
			<th>PRICE</th>
			<th>AUTHOR_NAME</th>
		</tr>
		<c:forEach var="r" items="${rs.rows }">
			<tr>

				<td><c:out value="${r.BOOK_ID }"></c:out></td>
				<td><c:out value="${r.BOOK_NAME }"></c:out></td>
				<td><c:out value="${r.PRICE }"></c:out></td>
				<td><c:out value="${r.AUTHOR_NAME }"></c:out></td>
			</tr>
		</c:forEach>
	</table>

</body>
</html>