<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/home.css">
</head>
<body>
    <%@ include file="/WEB-INF/jsp/sidebar.jsp" %>

    <main class="container">
        <h1>Welcome to the Inventory Management System</h1>
        <p>This web application allows you to manage items in your inventory. You can:</p>
        <ul>
            <li><strong>View all items</strong> in the inventory.</li>
            <li><strong>Add new items</strong> to your inventory.</li>
            <li><strong>Edit</strong> or <strong>delete</strong> existing items.</li>
        </ul>
        <p>Use the navigation menu to get started.</p>
    </main>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
