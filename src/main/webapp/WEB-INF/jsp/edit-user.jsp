<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit User - Inventory Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/sidebar.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/form.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/edit-user.css">
</head>
<body>
    <%@ include file="/WEB-INF/jsp/sidebar.jsp" %>

    <h1 id="title">Edit User</h1>

    <form:form id="form" action="${pageContext.request.contextPath}/maintenance/edit/${user.id}"
               method="post" modelAttribute="user">
        <%-- Shown for reference only: it has no "name", so it is not submitted --%>
        <label for="username">Username</label>
        <input type="text" id="username" class="readonly-input" value="<c:out value='${user.username}' />" readonly>

        <%-- Never put the stored password hash in the page --%>
        <label for="password">Password</label>
        <input type="password" id="password" class="readonly-input" placeholder="Unchanged" readonly>
        <%-- Filled in by the script below. Stays empty if the password is not being reset --%>
        <input type="hidden" name="temporaryPassword" id="temporaryPassword">

        <label for="role">Role</label>
        <form:select path="role" id="role">
            <form:option value="user" label="User" />
            <form:option value="admin" label="Admin" />
        </form:select>

        <button type="button" id="resetPasswordBtn" onclick="resetPassword()">Generate Temporary Password</button>
        <button type="submit" id="submit">Save</button>
    </form:form>

    <script>
        // Shows a new temporary password so the admin can copy it and pass it to the user
        function resetPassword() {
            const temporaryPassword = generateTemporaryPassword();

            const passwordField = document.getElementById('password');
            passwordField.value = temporaryPassword;
            passwordField.type = 'text';

            document.getElementById('temporaryPassword').value = temporaryPassword;
            document.getElementById('resetPasswordBtn').disabled = true;
        }

        // Builds an 8-character password that satisfies the registration rules.
        // Note: Math.random() is fine for a demo, but is not cryptographically secure.
        function generateTemporaryPassword() {
            const groups = ['ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz', '0123456789', '@$!%*?&'];
            const allCharacters = groups.join('');
            const pick = (characters) => characters[Math.floor(Math.random() * characters.length)];

            // One character from each group, then fill up to 8 from any group
            const password = groups.map(pick);
            while (password.length < 8) {
                password.push(pick(allCharacters));
            }

            // Shuffle so the first four positions are not predictable
            return password.sort(() => Math.random() - 0.5).join('');
        }
    </script>

    <%@ include file="/WEB-INF/jsp/footer.jsp" %>
</body>
</html>
