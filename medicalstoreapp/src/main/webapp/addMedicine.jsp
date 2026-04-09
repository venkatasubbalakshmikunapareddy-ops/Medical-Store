<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Medicine</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>

<body>

	<div class="container mt-4">

		<h3>Add Medicine</h3>

		<%
		String success = (String) request.getAttribute("successMsg");
		String error = (String) request.getAttribute("errorMsg");
		%>

		<%
		if (success != null) {
		%>

		<div class="alert alert-success">
			<%=success%>
		</div>

		<script>
			setTimeout(function() {
				window.location = "adminDashboard.jsp";
			}, 2000);
		</script>

		<%
		}
		%>

		<%
		if (error != null) {
		%>

		<div class="alert alert-danger">
			<%=error%>
		</div>

		<%
		}
		%>


		<form action="<%=request.getContextPath()%>/AddMedicineServlet"
			method="post">

			<div class="form-group">
				<label>Medicine Name</label> <input type="text" name="medName"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Category ID</label> <input type="number" name="categoryId"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Supplier ID</label> <input type="number" name="supplierId"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Batch No</label> <input type="text" name="batchNo"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Manufacture Date</label> <input type="date"
					name="manufactureDate" class="form-control" required>
			</div>

			<div class="form-group">
				<label>Expiry Date</label> <input type="date" name="expiryDate"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Price</label> <input type="number" step="0.01" name="price"
					class="form-control" required>
			</div>

			<div class="form-group">
				<label>Stock Quantity</label> <input type="number"
					name="stockQuantity" class="form-control" required>
			</div>

			<div class="form-group">
				<label>Description</label>
				<textarea name="description" class="form-control"></textarea>
			</div>

			<button type="submit" class="btn btn-primary">Add Medicine</button>

		</form>

	</div>

</body>
</html>