<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.*, com.app.model.Medicine, com.app.dao.MedicineDAO, com.app.dao.MedicineDAOImpl"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Medicines</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
	<div class="container mt-4">
		<h3>Search Medicines</h3>
		<form method="get" action="searchMedicine.jsp"
			class="form-inline mt-3 mb-3">
			<input type="text" name="query" class="form-control mr-2"
				placeholder="Enter medicine name" required>
			<button type="submit" class="btn btn-info">Search</button>
		</form>
		<%
		String query = request.getParameter("query");
		if (query != null) {
			MedicineDAO dao = new MedicineDAOImpl();
			List<Medicine> list = dao.searchMedicineByName(query); // implement search in DAO
			if (list.isEmpty()) {
		%>
		<p class="text-danger">
			No medicines found for "<%=query%>"
		</p>
		<%
		} else {
		%>
		<table class="table table-bordered table-striped mt-2">
			<thead class="thead-dark">
				<tr>
					<th>Medicine Name</th>
					<th>Price</th>
					<th>Stock</th>
					<th>Add to Cart</th>
				</tr>
			</thead>
			<tbody>
				<%
				for (Medicine m : list) {
					 out.println("MedId: " + m.getMedId() + " Name: " + m.getMedName() + "<br>");
				%>
				<tr>
					<td><%=m.getMedName()%></td>
					<td><%=m.getPrice()%></td>
					<td><%=m.getStockQuantity()%></td>
					<td>
						<form action="AddToCartServlet" method="post">

							<input type="hidden" name="med_id" value="<%=m.getMedId()%>">
							<input type="hidden" name="med_name" value="<%=m.getMedName()%>">
							<input type="hidden" name="price" value="<%=m.getPrice()%>">

							<input type="number" name="quantity" min="1"
								max="<%=m.getStockQuantity()%>" class="form-control mb-1"
								style="width: 80px;" required>

							<button type="submit" class="btn btn-success btn-sm">
								Add</button>

						</form>
					</td>
				</tr>
				<%
				}
				%>
			</tbody>
		</table>
		<%
		}
		}
		%>
	</div>
</body>
</html>