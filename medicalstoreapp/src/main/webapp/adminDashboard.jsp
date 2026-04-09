<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>Admin Dashboard</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body {
	background: #f2f4f7;
}

/* Center the dashboard */
.dashboard-wrapper {
	min-height: 85vh;
	display: flex;
	align-items: center;
	justify-content: center;
}

/* Card design */
.dashboard-card {
	height: 180px;
	font-size: 20px;
	font-weight: bold;
	border-radius: 12px;
	display: flex;
	align-items: center;
	justify-content: center;
	text-align: center;
	transition: 0.3s;
}

.dashboard-card:hover {
	transform: scale(1.05);
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
}
</style>

</head>

<body>

	<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
		<a class="navbar-brand" href="#">Welcome to Admin !!! </a>

		<div class="ml-auto">
			<a href="LogoutServlet" class="btn btn-danger">Logout</a>
		</div>
	</nav>


	<div class="container dashboard-wrapper">

		<div>

			<h3 class="text-center mb-5">Admin Dashboard</h3>

			<div class="row justify-content-center">

				<div class="col-md-5 mb-4">
					<a href="addMedicine.jsp"
						class="btn btn-success btn-block dashboard-card"> Add Medicine
					</a>
				</div>

				<div class="col-md-5 mb-4">
					<a href="viewMedicine.jsp"
						class="btn btn-info btn-block dashboard-card"> Manage
						Medicines </a>
				</div>

				<div class="col-md-5 mb-4">
					<a href="viewOrders.jsp"
						class="btn btn-warning btn-block dashboard-card"> View Orders
					</a>
				</div>

				<div class="col-md-5 mb-4">
					<a href="manageStock.jsp"
						class="btn btn-secondary btn-block dashboard-card"> Manage
						Stock </a>
				</div>

			</div>

		</div>

	</div>

</body>
</html>