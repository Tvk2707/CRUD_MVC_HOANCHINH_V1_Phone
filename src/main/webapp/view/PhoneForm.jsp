<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 07/06/2026
  Time: 13:30
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ADD Phone</title>
</head>
<body>
<h2>Add Phone</h2>
<form action="${pageContext.request.contextPath}/Phones/insert" method="post">
    <table>
        <tr>
            <td><label >ID:</label></td>
            <td><input type="text" name="id" value="${phones.id}"></td>
        </tr>
        <tr>
            <td><label >name:</label></td>
            <td><input type="text" name="name" value="${phones.name}"></td>
        </tr>
        <tr>
            <td><label >color:</label></td>
            <td><input type="text" name="color" value="${phones.color}"></td>
        </tr>
        <tr>
            <td><label >Price:</label></td>
            <td><input type="text" name="price" value="${phones.price}"></td>
        </tr>
        <tr>
            <td><label >Manufacturer:</label></td>
            <td><select name="manufacturerId">
                <c:forEach items="${manufacturers}" var="p">
                    <option value="${p.id}">
                            ${p.name}
                    </option>
                </c:forEach>
            </select></td>
        </tr>
        <tr>
            <td><label ></label></td>
            <td><input type="submit" value="save"></td>
        </tr>
    </table>
</form>
</body>
</html>