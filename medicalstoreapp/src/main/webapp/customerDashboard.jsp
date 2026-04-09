<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.app.dao.MedicineDAO"%>
<%@ page import="com.app.dao.MedicineDAOImpl"%>
<%@ page import="com.app.model.Medicine"%>

<%
MedicineDAO dao = new MedicineDAOImpl();
List<Medicine> medicines = dao.getAllMedicines();
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Dashboard</title>

<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

</head>

<body>

	<!-- ================= NAVBAR ================= -->

	<nav class="navbar navbar-expand-lg navbar-dark bg-success">
		<a class="navbar-brand" href="#">Medical Store</a>

		<div class="ml-auto">
			<a href="LogoutServlet" class="btn btn-danger">Logout</a>
		</div>

	</nav>


	<!-- ================= DASHBOARD OPTIONS ================= -->

	<div class="container mt-4">

		<h3>
			<%
			String name = (String) session.getAttribute("customerName");
			if (name == null) {
				name = "Customer";
			}
			%>

			Welcome
			<%=name%>
		</h3>

		<div class="row mt-4">

			<div class="col-md-3 mb-3">
				<a href="searchMedicine.jsp" class="btn btn-info btn-block">
					Search Medicines </a>
			</div>

			<div class="col-md-3 mb-3">
				<a href="cart.jsp" class="btn btn-warning btn-block"> View Cart
				</a>
			</div>

			<div class="col-md-3 mb-3">
				<a href="uploadPrescription.jsp" class="btn btn-primary btn-block">
					Upload Prescription </a>
			</div>

			<div class="col-md-3 mb-3">
				<a href="<%=request.getContextPath()%>/orderHistory.jsp" class="btn btn-secondary btn-block"> View Order History</a>"
					
			</div>

		</div>



		<!-- ================= MEDICINE DISPLAY ================= -->

		<h4 class="mt-5 mb-4 text-center">Available Medicines</h4>

		<div class="row">

			<%
			for (Medicine m : medicines) {
			%>

			<div class="col-md-4 mb-4">

				<div class="card h-100 shadow-sm border-0">

					<div class="card-body d-flex flex-column">

						<h5 class="card-title text-success font-weight-bold">
							<%=m.getMedName()%>
						</h5>

						<p class="card-text text-muted flex-grow-1">

							<b>Price :</b> ₹
							<%=m.getPrice()%>

							<br> <br> <b>Description :</b>
							<%=m.getDescription()%>

							<br> <br> <b>Stock Available :</b>

							<%
							if (m.getStockQuantity() > 0) {
							%>

							<span class="badge badge-success"> <%=m.getStockQuantity()%>
							</span>

							<%
							} else {
							%>

							<span class="badge badge-danger"> Out of Stock </span>

							<%
							}
							%>

						</p>


						<!-- ================= BUY BUTTON ================= -->

						<form action="<%=request.getContextPath()%>/CartServlet"
							method="post">

							<input type="hidden" name="customerId"
								value="<%=session.getAttribute("customerId")%>"> <input
								type="hidden" name="medId" value="<%=m.getMedId()%>"> <input
								type="hidden" name="quantity" value="1"> <input
								type="hidden" name="price" value="<%=m.getPrice()%>">

							<button class="btn btn-success btn-block"
								<%if (m.getStockQuantity() == 0) {%> disabled <%}%>>
								Buy Now</button>

						</form>

					</div>
				</div>
			</div>

			<%
			}
			%>

		</div>

	</div>

</body>
</html>