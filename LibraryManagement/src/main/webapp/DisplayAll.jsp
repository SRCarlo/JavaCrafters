<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/sql" prefix="s" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Book List</title>
</head>
<body>
    <h3>Book Details</h3>

    <s:setDataSource driver="oracle.jdbc.driver.OracleDriver" 
                     url="jdbc:oracle:thin:@localhost:1521:orcl" 
                     user="hr" 
                     password="hr" 
                     var="conn" />

    <s:query var="rs" dataSource="${conn}">
        select * from bookProject
    </s:query>

    <table border="3">
        <tr>
            <th>Book ID</th>
            <th>Book Name</th>
            <th>Price</th>
            <th>Quantity</th>
        </tr>

        <c:forEach var="r" items="${rs.rows}">
            <tr>
                <td><c:out value="${r.bookId}" /></td>
                <td><c:out value="${r.bookName}" /></td>
                <td><c:out value="${r.price}" /></td>
                <td><c:out value="${r.quantity}" /></td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
