<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ABC Company's Employee List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/styles.css">
</head>
<body>
<main class="page-shell">
    <h1>ABC Company's Employee List</h1>

    <div class="toolbar">
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/employees?action=new">Add New</a>
        <form class="search-form" action="${pageContext.request.contextPath}/employees" method="get">
            <input type="search" name="keyword" value="${keyword}" placeholder="Search here" aria-label="Search employee">
            <button class="btn btn-outline" type="submit">Search</button>
        </form>
    </div>

    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>No</th>
                <th>Employee Id</th>
                <th>Employee Name</th>
                <th>Birthday</th>
                <th>Phone Number</th>
                <th>Email</th>
                <th class="actions">Action</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="employee" items="${employees}" varStatus="status">
                <tr>
                    <td>${status.count}</td>
                    <td>${employee.employeeId}</td>
                    <td>${employee.employeeName}</td>
                    <td>${employee.birthday}</td>
                    <td>${employee.phoneNumber}</td>
                    <td>${employee.email}</td>
                    <td class="actions">
                        <a class="icon-link" title="Edit" href="${pageContext.request.contextPath}/employees?action=edit&id=${employee.employeeId}">Edit</a>
                        <a class="icon-link danger" title="Delete"
                           href="${pageContext.request.contextPath}/employees?action=delete&id=${employee.employeeId}"
                           onclick="return confirm('Delete this employee?')">Delete</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty employees}">
                <tr>
                    <td class="empty" colspan="7">No employees found.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </div>
</main>
</body>
</html>
