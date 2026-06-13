<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Form</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<main class="form-shell">
    <h1><c:choose><c:when test="${formAction == 'update'}">Edit Employee</c:when><c:otherwise>Add New Employee</c:otherwise></c:choose></h1>

    <form class="employee-form" action="${pageContext.request.contextPath}/employees" method="post" novalidate>
        <input type="hidden" name="action" value="${formAction}">

        <label>
            Employee Id
            <c:choose>
                <c:when test="${formAction == 'update'}">
                    <input type="text" name="employeeId" value="${employee.employeeId}" maxlength="20" readonly>
                </c:when>
                <c:otherwise>
                    <input type="text" name="employeeId" value="${employee.employeeId}" maxlength="20">
                </c:otherwise>
            </c:choose>
            <span class="error">${errors.employeeId}</span>
        </label>

        <label>
            Employee Name
            <input type="text" name="employeeName" value="${employee.employeeName}" maxlength="64">
            <span class="error">${errors.employeeName}</span>
        </label>

        <label>
            Birthday
            <input type="date" name="birthday" value="${employee.birthday}">
            <span class="error">${errors.birthday}</span>
        </label>

        <label>
            Phone Number
            <input type="text" name="phoneNumber" value="${employee.phoneNumber}" maxlength="11">
            <span class="error">${errors.phoneNumber}</span>
        </label>

        <label>
            Email
            <input type="email" name="email" value="${employee.email}">
            <span class="error">${errors.email}</span>
        </label>

        <div class="form-actions">
            <a class="btn btn-outline" href="${pageContext.request.contextPath}/employees">Cancel</a>
            <button class="btn btn-primary" type="submit">Save</button>
        </div>
    </form>
</main>
</body>
</html>
