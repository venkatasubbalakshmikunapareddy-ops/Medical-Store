<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.*, com.app.model.Medicine, com.app.dao.MedicineDAO, com.app.dao.MedicineDAOImpl"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manage Medicines</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body {
	background: linear-gradient(to right, #eef2f3, #dfe9f3);
	font-family: 'Segoe UI', sans-serif;
}

.header {
	background: linear-gradient(45deg, #ff7e5f, #feb47b);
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

.badge-custom {
	padding: 6px 10px;
	border-radius: 20px;
	font-size: 12px;
}

.btn-custom {
	border-radius: 20px;
	padding: 4px 10px;
}
</style>

</head>

<body>

<div class="container mt-4">

	<!-- 🔷 HEADER -->
	<div class="header d-flex justify-content-between align-items-center">
		<h4 class="mb-0">💊 Manage Medicines</h4>
		<a href="adminDashboard.jsp" class="btn btn-light btn-sm">⬅ Dashboard</a>
	</div>

	<div class="card p-4 mt-3">

		<table class="table table-bordered table-hover mt-3">

			<thead>
				<tr>
					<th>ID</th>
					<th>Name</th>
					<th>Category</th>
					<th>Supplier</th>
					<th>Batch</th>
					<th>Expiry</th>
					<th>Price</th>
					<th>Stock</th>
					<th>Action</th>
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

					<td><%=m.getCategoryId()%></td>

					<td><%=m.getSupplierId()%></td>

					<td><%=m.getBatchNo()%></td>

					<td><%=m.getExpiryDate()%></td>

					<td>
						<span class="badge badge-success badge-custom">
							₹<%=m.getPrice()%>
						</span>
					</td>

					<td>
						<span class="badge 
							<%= m.getStockQuantity() < 10 ? "badge-danger" : "badge-info" %> badge-custom">
							<%=m.getStockQuantity()%>
						</span>
					</td>

					<td>

						<a href="editMedicine.jsp?id=<%=m.getMedId()%>"
							class="btn btn-warning btn-sm btn-custom">
							Edit
						</a>

						<form action="<%=request.getContextPath()%>/DeleteMedicine"
							method="post" style="display:inline;">

							<input type="hidden" name="medId" value="<%=m.getMedId()%>">

							<button class="btn btn-danger btn-sm btn-custom"
								onclick="return confirm('Delete this medicine?')">
								Delete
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