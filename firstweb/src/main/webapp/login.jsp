<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Form</title>
<style>
body {
	font-family: Arial, sans-serif;
	background-color: #f2f2f2;
}

.container {
	width: 350px;
	margin: 100px auto;
	background: white;
	padding: 20px;
	border-radius: 8px;
	box-shadow: 0px 0px 10px #ccc;
}

h2 {
	text-align: center;
}

input[type=text], input[type=password] {
	width: 100%;
	padding: 10px;
	margin: 8px 0;
	box-sizing: border-box;
}

input[type=submit] {
	width: 100%;
	padding: 10px;
	background-color: #007bff;
	color: white;
	border: none;
	cursor: pointer;
}

input[type=submit]:hover {
	background-color: #0056b3;
}

.error {
	color: red;
	text-align: center;
}
</style>
</head>
<body>
	<div class="container">
		<h2>Login Form</h2>
		<%
		String error = request.getParameter("error");
		if(error != null) {
		%>
				<p class="error">Invalid Username or Password</p>
				<%
		}
		%>
		<form action="login" method="post">
			<label>Username:</label> <input type="text" name="username" required>
			<label>Password:</label> <input type="password" name="password"
				required> <input type="submit" value="Login">
		</form>
	</div>
</body>
</html>