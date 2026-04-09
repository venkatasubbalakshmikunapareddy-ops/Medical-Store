<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*" %>
<%@ page import="com.app.model.Order, com.app.model.OrderItem" %>
<%@ page import="com.app.dao.OrderDAO, com.app.dao.OrderDAOImpl" %>

<%
    // Session check
    Integer customerId = (Integer) session.getAttribute("customerId");
    if(customerId == null){
        response.sendRedirect("login.jsp");
        return;
    }

    OrderDAO orderDao = new OrderDAOImpl();
    List<Order> orders = orderDao.getOrdersByCustomer(customerId);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order History</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
    body {
        background-color: #f8f9fa;
    }
    .card {
        margin-bottom: 20px;
        border-radius: 10px;
        box-shadow: 0 3px 6px rgba(0,0,0,0.1);
    }
</style>

</head>

<body>

<div class="container mt-4">

    <h3 class="mb-4 text-center text-success">My Orders</h3>

    <%
        if(orders == null || orders.isEmpty()){
    %>
        <div class="alert alert-danger text-center">
            You have no past orders.
        </div>
    <%
        } else {

            for(Order o : orders){

                // 🔥 Get order items (medicine details)
                List<OrderItem> items = orderDao.getItemsByOrderId(o.getOrderId());
    %>

    <div class="card p-3">
        <div class="row">

            <!-- Order Details -->
            <div class="col-md-4">
                <p><b>Order ID:</b> <%=o.getOrderId()%></p>
                <p><b>Date:</b> <%=o.getOrderDate()%></p>
                <p><b>Status:</b> <span class="text-success"><%=o.getOrderStatus()%></span></p>
            </div>

            <!-- Medicines -->
            <div class="col-md-5">
                <p><b>Medicines:</b></p>
                <%
                    if(items != null && !items.isEmpty()){
                        for(OrderItem item : items){
                %>
                    <div>
                        <%=item.getProductName()%> 
                        (Qty: <%=item.getQuantity()%>) 
                        - ₹ <%=item.getPrice()%>
                    </div>
                <%
                        }
                    } else {
                %>
                    <span class="text-danger">No items found</span>
                <%
                    }
                %>
            </div>

            <!-- Amount -->
            <div class="col-md-3 text-right">
                <h5>Total: ₹ <%=o.getTotalAmount()%></h5>
                <p><b>Payment:</b> <%=o.getPaymentMode()%></p>
            </div>

        </div>
    </div>

    <%
            }
        }
    %>

    <!-- Buttons -->
    <div class="text-center mt-4">
        <a href="customerDashboard.jsp" class="btn btn-success">Back to Dashboard</a>
        <a href="LogoutServlet" class="btn btn-danger">Logout</a>
    </div>

</div>

</body>
</html>