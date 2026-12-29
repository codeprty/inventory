<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Confirm Deletion - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/delete.css">
</head>
<body>
    <%-- Shared by items and users: work out the text and links first --%>
    <c:set var="contextPath" value="${pageContext.request.contextPath}" />
    <c:choose>
        <c:when test="${not empty item}">
            <c:set var="type" value="item" />
            <c:set var="name" value="${item.name}" />
            <c:set var="deleteUrl" value="${contextPath}/items/delete/${item.id}" />
            <c:set var="cancelUrl" value="${contextPath}/items" />
        </c:when>
        <c:otherwise>
            <c:set var="type" value="user" />
            <c:set var="name" value="${user.username}" />
            <c:set var="deleteUrl" value="${contextPath}/maintenance/delete/${user.id}" />
            <c:set var="cancelUrl" value="${contextPath}/maintenance" />
        </c:otherwise>
    </c:choose>

    <div id="confirmation-container">
        <h1>Confirm Deletion</h1>
        <p>Are you sure you want to delete the ${type}: <strong><c:out value="${name}" /></strong>?</p>

        <%-- Deleting uses POST, so that simply visiting a link can never delete anything --%>
        <form method="post" action="${deleteUrl}">
            <div class="action-buttons">
                <button type="submit" id="confirm-delete-btn">Yes, Delete</button>
                <a href="${cancelUrl}" id="cancel-btn">No, Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
