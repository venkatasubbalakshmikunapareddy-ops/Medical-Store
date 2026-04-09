<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Registration</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<style>
body {
	background-color: #f8f9fa;
}

.container {
	margin-top: 100px;
}

.card {
	padding: 20px;
}
</style>
</head>
<body>

	<div class="container">
		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="card shadow">
					<h3 class="text-center mb-4">Customer Registration</h3>

					<% 
                    String error = request.getParameter("error");
                    String success = request.getParameter("success");
                    if(error != null){ %>
					<div class="alert alert-danger"><%= error %></div>
					<% } else if(success != null){ %>
					<div class="alert alert-success"><%= success %></div>
					<% } %>

					<form action="CustomerRegisterServlet" method="post">
						<div class="form-group">
							<label>Name</label> <input type="text" name="name"
								class="form-control" required>
						</div>
						<div class="form-group">
							<label>Email</label> <input type="email" name="email"
								class="form-control" required>
						</div>
						<div class="form-group">
							<label>Password</label> <input type="password" name="password"
								class="form-control" required>
						</div>
						<div class="form-group">
							<label>Phone</label> <input type="text" name="phone"
								class="form-control" required>
						</div>
						<div class="form-group">
							<label>Address</label> <input type="text" name="address"
								class="form-control" required>
						</div>
						<button type="submit" class="btn btn-success btn-block">Register</button>
					</form>

				</div>
			</div>
		</div>
	</div>

</body>
</html>