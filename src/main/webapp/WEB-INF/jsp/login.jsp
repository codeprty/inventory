<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/form.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/auth.css">
</head>
<body>
    <h1 id="title">Login</h1>

    <form:form id="form" action="${pageContext.request.contextPath}/login" method="post" modelAttribute="user">
        <label for="username">Username</label>
        <form:input path="username" id="username" placeholder="Type your username here" required="true" />

        <label for="password">Password</label>
        <form:input type="password" path="password" id="password"
                    placeholder="Type your password here" required="true" />

        <%-- Success message passed on after registration --%>
        <c:if test="${not empty message}">
            <div class="alert alert-success">${message}</div>
        </c:if>

        <%-- "Invalid username or password" error from the controller --%>
        <div class="alert">
            <form:errors path="*" cssClass="error" />
        </div>

        <button type="submit">Login</button>
    </form:form>

    <div id="register-prompt">
        <p>Don't have an account? <a href="${pageContext.request.contextPath}/register">Register here</a></p>
    </div>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
