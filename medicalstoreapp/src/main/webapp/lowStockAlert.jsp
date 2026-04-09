<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page
	import="java.util.*, com.app.model.Medicine, com.app.dao.MedicineDAO, com.app.dao.MedicineDAOImpl"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Low Stock Alert</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
	<div class="container mt-4">
		<h3>Low Stock Medicines</h3>
		<%
    MedicineDAO dao = new MedicineDAOImpl();
    List<Medicine> list = dao.getLowStockMedicines(10); // method returns medicines with stock <=10
        if(list.isEmpty()){
    %>
		<p class="text-success">No low stock alerts. All medicines have
			sufficient stock.</p>
		<%
        } else {
    %>
		<table class="table table-bordered table-striped">
			<thead class="thead-dark">
				<tr>
					<th>Medicine Name</th>
					<th>Stock Quantity</th>
				</tr>
			</thead>
			<tbody>
				<%
                for(Medicine m : list){
            %>
				<tr>
					<td><%=m.getMedName()%></td>
					<td class="text-danger"><%=m.getStockQuantity()%></td>
				</tr>
				<% } %>
			</tbody>
		</table>
		<% } %>
	</div>
</body>
</html>