<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Items - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/table.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/list.css">
</head>
<body>
    <%@ include file="/WEB-INF/jsp/sidebar.jsp" %>

    <h1 id="title">Item List</h1>
    <%@ include file="/WEB-INF/jsp/messages.jsp" %>

    <%-- The same button searches, or clears the search that is currently shown --%>
    <form id="search-form" method="get" action="${pageContext.request.contextPath}/items">
        <input type="text" id="search-bar" name="search" placeholder="Search by item name" value="<c:out value='${search}' />">
        <input type="hidden" name="action" value="${isSearchActive ? 'clear' : 'search'}">
        <button type="submit">${isSearchActive ? 'Clear' : 'Search'}</button>
    </form>

    <div id="list-container">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Description</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${items}">
                    <tr>
                        <td>${item.id}</td>
                        <td><c:out value="${item.name}" /></td>
                        <td><c:out value="${item.description}" /></td>
                        <td>${item.price}</td>
                        <td>${item.quantity}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/items/edit/${item.id}"
                               class="action-btn edit-btn">Edit</a>
                            <a href="${pageContext.request.contextPath}/items/confirmDelete/${item.id}"
                               class="action-btn delete-btn">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <c:if test="${empty items}">
            <p>No items found.</p>
        </c:if>
    </div>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
