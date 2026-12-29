<%-- Navigation menu, included at the top of <body> by pages shown after login --%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div id="navbar">
    <%-- Hamburger button that opens and closes the sidebar --%>
    <button type="button" id="toggle-btn">&#9776;</button>

    <nav id="sidebar">
        <ul>
            <li><a href="${pageContext.request.contextPath}/home">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/items">All Items</a></li>
            <li><a href="${pageContext.request.contextPath}/items/add">New Item</a></li>
            <%-- Only admins see this link (the role is stored in the session at login) --%>
            <c:if test="${sessionScope.role == 'admin'}">
                <li><a href="${pageContext.request.contextPath}/maintenance">Maintenance</a></li>
            </c:if>
            <li><a href="${pageContext.request.contextPath}/items/logout">Logout</a></li>
        </ul>
    </nav>
</div>

<script>
    document.getElementById('toggle-btn').addEventListener('click', function () {
        document.getElementById('sidebar').classList.toggle('active');
    });
</script>
