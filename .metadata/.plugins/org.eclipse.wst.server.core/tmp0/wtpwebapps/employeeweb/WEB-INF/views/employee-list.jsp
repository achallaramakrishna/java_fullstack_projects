<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employees List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">Spring MVC + Hibernate</a>
    </div>
</nav>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <div>
            <h2 class="mb-0">Employee List</h2>
            <p class="text-muted mb-0">Data fetched from MySQL using Hibernate</p>
        </div>
        <a href="${pageContext.request.contextPath}/employees/add" class="btn btn-success">+ Add Employee</a>
    </div>
        <div class="card shadow-sm">
        <div class="card-body">
            <table class="table table-bordered table-hover align-middle">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Department</th>
                        <th>Salary</th>
                        <th style="width: 180px;">Actions</th>
                    </tr>
                </thead>
<tbody>
                    <c:forEach var="emp" items="${employees}">
                        <tr>
                            <td>${emp.empId}</td>
                            <td>${emp.empName}</td>
                            <td>${emp.email}</td>
                            <td><span class="badge text-bg-info">${emp.department}</span></td>
                            <td>₹ ${emp.salary}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/employees/edit/${emp.empId}" class="btn btn-sm btn-primary">Edit</a>
                                <a href="${pageContext.request.contextPath}/employees/delete/${emp.empId}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Delete this employee?')">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty employees}">
                        <tr>
                            <td colspan="6" class="text-center text-muted">No employees found.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>
</html>
