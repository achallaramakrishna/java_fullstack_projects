<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Add Employee</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">Spring MVC + Hibernate</a>
    </div>
</nav>

<div class="container mt-4">
    <div class="card shadow-sm">
        <div class="card-header bg-success text-white">
            <h4 class="mb-0">${mode == 'add' ? 'Add Employee' : 'Edit Employee'}	</h4>
        </div>

        <div class="card-body">

            <form:form action="${pageContext.request.contextPath}/employees/save"
                       method="post"
                       modelAttribute="employee">

				<form:hidden path="empId"/>
                <div class="mb-3">
                    <label class="form-label">Employee Name</label>
                    <form:input path="empName" class="form-control" required="true"/>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <form:input path="email" type="email" class="form-control" required="true"/>
                </div>

                <div class="mb-3">
                    <label class="form-label">Salary</label>
                    <form:input path="salary" type="number" step="0.01" class="form-control" required="true"/>
                </div>

                <div class="mb-3">
                    <label class="form-label">Department</label>
                    <form:select path="department" class="form-select" required="true">
                        <form:option value="" label="-- Select Department --"/>
                        <form:option value="IT" label="IT"/>
                        <form:option value="HR" label="HR"/>
                        <form:option value="Finance" label="Finance"/>
                        <form:option value="Training" label="Training"/>
                        <form:option value="Operations" label="Operations"/>
                    </form:select>
                </div>

                <button type="submit" class="btn btn-success">Save Employee</button>
                <a href="${pageContext.request.contextPath}/employees" class="btn btn-secondary">Cancel</a>

            </form:form>

        </div>
    </div>
</div>

</body>
</html>