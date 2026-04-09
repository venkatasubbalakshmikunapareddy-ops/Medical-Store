<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page
	import="java.util.*, com.app.model.Medicine, com.app.dao.MedicineDAO, com.app.dao.MedicineDAOImpl"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Stock</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body {
	background: linear-gradient(to right, #eef2f3, #dfe9f3);
	font-family: 'Segoe UI', sans-serif;
}

.header {
	background: linear-gradient(45deg, #28a745, #5dd39e);
	padding: 15px 20px;
	border-radius: 10px;
	color: white;
}

.card {
	border-radius: 15px;
	box-shadow: 0 6px 18px rgba(0,0,0,0.15);
}

.table th {
	background-color: #343a40;
	color: white;
	text-align: center;
}

.table td {
	text-align: center;
	vertical-align: middle;
}

.table tbody tr:hover {
	background-color: #f1f9ff;
	transition: 0.3s;
}

.btn-update {
	border-radius: 20px;
	padding: 4px 12px;
}

input[type="number"] {
	border-radius: 20px;
	width: 120px;
	text-align: center;
}
</style>

</head>

<body>

	<div class="container mt-4">

		<!-- 🔷 HEADER -->
		<div class="header d-flex justify-content-between align-items-center">
			<h4 class="mb-0">💊 Manage Medicine Stock</h4>
			<a href="adminDashboard.jsp" class="btn btn-light btn-sm">⬅ Dashboard</a>
		</div>

		<div class="card p-4 mt-3">

			<%
			String msg = request.getParameter("msg");

			if ("updated".equals(msg)) {
			%>

			<div class="alert alert-success text-center">
				✔ Stock Updated Successfully! Redirecting...
			</div>

			<script>
				setTimeout(function() {
					window.location.href = "adminDashboard.jsp";
				}, 2000);
			</script>

			<%
			}
			%>

			<!-- 📋 TABLE -->
			<table class="table table-bordered table-hover mt-3">

				<thead>
					<tr>
						<th>ID</th>
						<th>Medicine Name</th>
						<th>Stock</th>
						<th>Update</th>
					</tr>
				</thead>

				<tbody>

					<%
					MedicineDAO dao = new MedicineDAOImpl();
					List<Medicine> list = dao.getAllMedicines();

					for (Medicine m : list) {
					%>

					<tr>

						<td><b>#<%=m.getMedId()%></b></td>

						<td><%=m.getMedName()%></td>

						<td>
							<span class="badge badge-info p-2">
								<%=m.getStockQuantity()%>
							</span>
						</td>

						<td>

							<form action="<%=request.getContextPath()%>/UpdateStockServlet"
								method="post" class="form-inline justify-content-center">

								<input type="hidden" name="medId" value="<%=m.getMedId()%>">

								<input type="number" name="stockQuantity"
									class="form-control mr-2"
									placeholder="Qty" min="1" required>

								<button type="submit" class="btn btn-success btn-sm btn-update">
									Update
								</button>

							</form>

						</td>

					</tr>

					<%
					}
					%>

				</tbody>

			</table>

		</div>

	</div>

</body>
</html>