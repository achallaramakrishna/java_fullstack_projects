<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>
<html>
<head>
    <title>Spring MVC Hibernate Demo</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">Spring MVC + Hibernate</a>
    </div>
</nav>

<div class="container mt-5">
    <div class="p-5 bg-white rounded shadow-sm border">
        <h1 class="display-6">Spring MVC Maven Web Project</h1>
        <p class="lead">This project connects to MySQL using Spring + Hibernate, fetches employee records, and displays them in JSP using Bootstrap.</p>
        <a href="${pageContext.request.contextPath}/employees" class="btn btn-primary btn-lg">View Employees</a>
        <a href="${pageContext.request.contextPath}/employees/add" class="btn btn-outline-success btn-lg">Add Employee</a>
    </div>

</div>



</body>
</html>