<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false"%>
   
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employee details</title>
</head>
<body>
	<h1> Employee Details </h1>
	
	<h2> Id : ${employee.empId} </h2>
	<h2> Name : ${employee.empName} </h2>
	<h2> Salary : ${employee.salary} </h2>
	<h2> Department : ${employee.department} </h2>
</body>
</html>