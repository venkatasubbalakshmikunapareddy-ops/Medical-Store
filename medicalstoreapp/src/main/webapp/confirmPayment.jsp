<%@ page language="java" contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirm Payment</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
    body { background-color: #f8f9fa; }
    .card-box { max-width: 500px; margin: 60px auto; }
</style>
</head>

<body>

<div class="container card-box">
    <div class="card p-4 text-center shadow">

        <h3 class="text-success mb-3">Confirm Payment</h3>

        <h4>Total Amount: ₹ <%=request.getAttribute("totalAmount")%></h4>

        <hr>

        <p><b>Delivery Address:</b></p>
        <p>
            <%=request.getAttribute("address")%>, 
            <%=request.getAttribute("city")%> - 
            <%=request.getAttribute("pincode")%>
        </p>

        <p><b>Mobile:</b> <%=request.getAttribute("mobile")%></p>

        <form action="PlaceOrderServlet" method="post">

            <!-- Hidden fields -->
            <input type="hidden" name="paymentMode" value="CARD">
            <input type="hidden" name="customerId" value="<%=session.getAttribute("customerId")%>">

            <input type="hidden" name="mobile" value="<%=request.getAttribute("mobile")%>">
            <input type="hidden" name="address" value="<%=request.getAttribute("address")%>">
            <input type="hidden" name="city" value="<%=request.getAttribute("city")%>">
            <input type="hidden" name="pincode" value="<%=request.getAttribute("pincode")%>">

            <input type="hidden" name="cardNumber" value="<%=request.getAttribute("cardNumber")%>">

            <button class="btn btn-success btn-lg mt-3 w-100">
                Pay Now
            </button>
        </form>

    </div>
</div>

</body>
</html>