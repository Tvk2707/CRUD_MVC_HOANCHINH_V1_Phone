<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 07/06/2026
  Time: 11:54
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ListPhone</title>
</head>
<body>
<a href="${pageContext.request.contextPath}/Phones/new"> AddPhone</a>
<h2>ListPhone</h2>
<table border="1">
  <tr>
    <th>ID</th>
    <th>Name</th>
    <th>Color</th>
    <th>Price</th>
    <th>manufacturer</th>
  <th>Action</th>
    <tr>
    <c:forEach var="tempPhone" items="${phones}">
      <tr>
  <td>${tempPhone.id}</td>
  <td>${tempPhone.name}</td>
  <td>${tempPhone.color}</td>
  <td>${tempPhone.price}</td>
  <td>${tempPhone.manufacturer.name}</td>
  <td>
    <a  class="bnt" href="${pageContext.request.contextPath}/Phones/edit?id=${tempPhone.id}">Edit</a>
    <a  class="bnt" href="${pageContext.request.contextPath}/Phones/delete?id=${tempPhone.id}">Delete</a>
  </td>
</tr>
    </c:forEach>
</tr>
  </tr>
</table>

</body>
</html>
