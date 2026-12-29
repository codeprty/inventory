<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%-- One form for both adding and editing: an existing item already has an ID --%>
<c:set var="isEdit" value="${not empty item.id}" />

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${isEdit ? 'Edit Item' : 'New Item'} - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/form.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/item-form.css">
</head>
<body>
    <%@ include file="/WEB-INF/jsp/sidebar.jsp" %>

    <h1 id="title">${isEdit ? 'Edit Item' : 'New Item'}</h1>

    <c:set var="formAction" value="${pageContext.request.contextPath}/items/add" />
    <c:if test="${isEdit}">
        <c:set var="formAction" value="${pageContext.request.contextPath}/items/edit/${item.id}" />
    </c:if>

    <%-- modelAttribute links the inputs to the fields of the Item object --%>
    <form:form id="form" action="${formAction}" method="post" modelAttribute="item">
        <label for="name">Name</label>
        <form:input path="name" id="name" maxlength="100" placeholder="Type item name here" required="true" />
        <form:errors path="name" cssClass="error" />

        <label for="description">Description</label>
        <form:textarea path="description" id="description" rows="3"
                       placeholder="Type item description here" required="true" maxlength="255" />
        <form:errors path="description" cssClass="error" />

        <label for="price">Price</label>
        <form:input type="number" step="0.01" min="0.01" path="price" id="price"
                    placeholder="Type item price here" required="true" />
        <form:errors path="price" cssClass="error" />

        <label for="quantity">Quantity</label>
        <form:input type="number" min="0" path="quantity" id="quantity"
                    placeholder="Type item quantity here" required="true" />
        <form:errors path="quantity" cssClass="error" />

        <button type="submit" id="submit">${isEdit ? 'Update' : 'Add'}</button>
    </form:form>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
