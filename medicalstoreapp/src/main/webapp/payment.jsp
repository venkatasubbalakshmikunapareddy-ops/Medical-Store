<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Payment Method</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<style>
body {
	background-color: #f8f9fa;
}

.card-container {
	max-width: 600px;
	margin: 50px auto;
}

.payment-option {
	border: 2px solid #e0e0e0;
	border-radius: 8px;
	padding: 20px;
	margin-bottom: 15px;
	cursor: pointer;
}

.payment-option:hover {
	border-color: #28a745;
	background-color: #e9f7ef;
}

.card-details {
	display: none;
	margin-top: 15px;
}
</style>
<script>
	function toggleCardDetails(value) {
		if (value === 'CARD') {
			document.getElementById('cardDetails').style.display = 'block';
			document.getElementById('cardNumber').required = true;
			document.getElementById('expiryDate').required = true;
			document.getElementById('cvv').required = true;
		} else {
			document.getElementById('cardDetails').style.display = 'none';
			document.getElementById('cardNumber').required = false;
			document.getElementById('expiryDate').required = false;
			document.getElementById('cvv').required = false;
		}
	}

	function handlePaymentSubmit() {
		var paymentMode = document
				.querySelector('input[name="paymentMode"]:checked');

		if (paymentMode.value === "CARD") {
			document.getElementById("paymentForm").action = "CardPaymentServlet";
		} else {
			document.getElementById("paymentForm").action = "PlaceOrderServlet";
		}
	}
</script>
</head>
<body>
	<div class="container card-container">
		<div class="card p-4">
			<h3 class="mb-4 text-center text-success">Confirm Your Payment</h3>

			<!-- Delivery Info Summary -->
			<div class="mb-4">
				<h5>Delivery Information:</h5>
				<p>
					<strong>Mobile:</strong>
					<%=request.getParameter("mobile")%></p>
				<p>
					<strong>Address:</strong>
					<%=request.getParameter("address")%>,
					<%=request.getParameter("city")%>,
					<%=request.getParameter("pincode")%></p>
			</div>

			<form id="paymentForm" action="PlaceOrderServlet" method="post">
				<input type="hidden" name="customerId"
					value="<%=request.getParameter("customerId")%>"> <input
					type="hidden" name="mobile"
					value="<%=request.getParameter("mobile")%>"> <input
					type="hidden" name="address"
					value="<%=request.getParameter("address")%>"> <input
					type="hidden" name="city" value="<%=request.getParameter("city")%>">
				<input type="hidden" name="pincode"
					value="<%=request.getParameter("pincode")%>">

				<h5 class="mb-3">Select Payment Method:</h5>

				<div class="payment-option form-check">
					<input class="form-check-input" type="radio" name="paymentMode"
						id="cod" value="COD" required onclick="toggleCardDetails('COD')">
					<label class="form-check-label font-weight-bold" for="cod">Cash
						on Delivery (COD)</label>
					<p class="small text-muted mt-1">Pay at your doorstep on
						delivery.</p>
				</div>

				<div class="payment-option form-check">
					<input class="form-check-input" type="radio" name="paymentMode"
						id="card" value="CARD" onclick="toggleCardDetails('CARD')">
					<label class="form-check-label font-weight-bold" for="card">Card
						Payment</label>
					<p class="small text-muted mt-1">Enter your card details below.</p>
				</div>

				<!-- Card Details -->
				<div id="cardDetails" class="card-details">
					<div class="form-group">
						<label>Card Number</label> <input type="text" name="cardNumber"
							id="cardNumber" class="form-control" maxlength="16"
							placeholder="1234 5678 9012 3456">
					</div>
					<div class="form-group">
						<label>Expiry Date</label> <input type="text" name="expiryDate"
							id="expiryDate" class="form-control" placeholder="MM/YY">
					</div>
					<div class="form-group">
						<label>CVV</label> <input type="password" name="cvv" id="cvv"
							class="form-control" maxlength="3" placeholder="123">
					</div>
				</div>

				<button type="submit" onclick="handlePaymentSubmit()"
					class="btn btn-success btn-lg mt-3 w-100">SUBMIT </button>
					
			</form>
		</div>
	</div>
</body>
</html>