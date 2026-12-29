<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Accounts - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/table.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/maintenance.css">
</head>
<body>
    <%@ include file="/WEB-INF/jsp/sidebar.jsp" %>

    <h1 id="title">User Account List</h1>
    <%@ include file="/WEB-INF/jsp/messages.jsp" %>

    <form id="search-form" method="get" action="${pageContext.request.contextPath}/maintenance">
        <input type="text" id="search-bar" name="search" placeholder="Search by username" value="<c:out value='${search}' />">
        <input type="hidden" name="action" value="${isSearchActive ? 'clear' : 'search'}">
        <button type="submit">${isSearchActive ? 'Clear' : 'Search'}</button>
    </form>

    <div id="list-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Username</th>
                    <th>Role</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="user" items="${users}">
                    <tr>
                        <td>${user.id}</td>
                        <td><c:out value="${user.username}" /></td>
                        <td>${user.role}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/maintenance/edit/${user.id}"
                               class="action-btn edit-btn">Edit</a>
                            <a href="${pageContext.request.contextPath}/maintenance/confirmDelete/${user.id}"
                               class="action-btn delete-btn">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <c:if test="${empty users}">
            <p>No users found.</p>
        </c:if>
    </div>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
