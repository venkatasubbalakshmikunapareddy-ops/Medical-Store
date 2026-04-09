<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    // Session check
    Integer customerId = (Integer) session.getAttribute("customerId");
    if(customerId == null){
        response.sendRedirect("login.jsp"); // redirect if not logged in
        return;
    }

    // Payment mode passed from PlaceOrderServlet
    String paymentMode = (String) request.getAttribute("paymentMode");

    // Only show COD success page
    if(paymentMode == null || !paymentMode.equals("COD")){
        response.sendRedirect("customerDashboard.jsp"); // redirect if not COD
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Placed Successfully</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-lg">
        <div class="card-body text-center">
            <h2 class="text-success mb-3">Order Placed Successfully!</h2>
            <p class="mb-4">Your order has been placed using <b>Cash on Delivery (COD)</b>.</p>

            <a href="orderHistory.jsp" class="btn btn-primary btn-lg mr-2">View Order History</a>
            <a href="LogoutServlet" class="btn btn-danger btn-lg">Logout</a>
        </div>
    </div>
</div>

</body>
</html>