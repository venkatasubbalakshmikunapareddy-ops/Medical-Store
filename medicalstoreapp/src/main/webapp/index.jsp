<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Online Medical Store</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<style>
body {
	height: 100vh;
	background: linear-gradient(to right, #4facfe, #00f2fe);
	display: flex;
	justify-content: center;
	align-items: center;
	font-family: Arial, Helvetica, sans-serif;
}

.main-card {
	width: 420px;
	border-radius: 15px;
	box-shadow: 0px 8px 20px rgba(0, 0, 0, 0.3);
	background-color: white;
	padding: 30px;
}

.title {
	font-weight: bold;
	color: #2c3e50;
}

button {
	width: 100%;
	padding: 12px;
	margin-bottom: 15px;
	font-size: 16px;
	cursor: pointer;
}
</style>
</head>
<body>

<div class="main-card text-center">
	<h2 class="title mb-2">ONLINE MEDICAL STORE</h2>
	<p class="text-muted mb-4">APPLICATION</p>

	<div class="container">
		<a href="adminLogin.jsp" class="btn btn-danger btn-lg btn-block">Admin Login</a>
		<a href="customerRegister.jsp" class="btn btn-success btn-lg btn-block">Customer Register</a>
		<a href="customerLogin.jsp" class="btn btn-primary btn-lg btn-block">Customer Login</a>
	</div>

	<hr>
	<p class="text-muted small">© 2026 Online Medical Store</p>
</div>
</body>
</html>