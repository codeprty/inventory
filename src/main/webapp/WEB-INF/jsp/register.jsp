<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/form.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/auth.css">
</head>
<body>
    <h1 id="title">Register</h1>

    <form:form id="form" action="${pageContext.request.contextPath}/register" method="post" modelAttribute="user">
        <label for="username">Username</label>
        <form:input path="username" id="username" placeholder="Type your username here" required="true" />
        <form:errors path="username" cssClass="error" />

        <label for="password">Password</label>
        <form:input type="password" path="password" id="password"
                    placeholder="Type your password here" required="true" />
        <form:errors path="password" cssClass="error" />

        <button type="submit">Register</button>
    </form:form>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
