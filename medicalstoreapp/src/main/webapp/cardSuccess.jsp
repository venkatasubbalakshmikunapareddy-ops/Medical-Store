<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Payment Success</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>

<body class="bg-light">

	<div class="container mt-5">
		<div class="card text-center p-4">

			<h2 class="text-success">Payment Successful!</h2>
			<h4>Your Order has been Confirmed !!! </h4>

			<p class="mt-3">Thank you for shopping with us.</p>

			<p>
				<b>Card Used:</b>
				<%=request.getAttribute("cardNumber")%></p>

			<a href="<%=request.getContextPath()%>/orderHistory.jsp"
				class="btn btn-primary mt-3"> View Order History </a> <a
				href="<%=request.getContextPath()%>/LogoutServlet"
				class="btn btn-danger mt-3"> Logout </a>

		</div>
	</div>

</body>
</html>