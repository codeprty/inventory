<%-- One-time success or error message set by a controller before redirecting --%>
<c:if test="${not empty message}">
    <p class="flash flash-success"><c:out value="${message}" /></p>
</c:if>
<c:if test="${not empty error}">
    <p class="flash flash-error"><c:out value="${error}" /></p>
</c:if>
