<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Login</title>
</head>
<body>
<div class="row">
<div class=col-6>
<img src="../img/girl-img.jpg" alt="img"/>
</div>
<div class=col-6>
<form method="post" action="LoginForm">
<h1>Staff Login</h1>
<input type="text" placeholder="Enter your  id" name="id" required>
<br>
<input type="text" placeholder="Enter your password" name="password" required>
<br> 
<button type="submit">Login</button>
</form>
<p>Don't have account?<a href="RegisterForm.jsp">Sign Up</a></p>
</div>
</div>
</body>
</html>