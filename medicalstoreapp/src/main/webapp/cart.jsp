<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.app.dao.CartDAO" %>
<%@ page import="com.app.dao.CartDAOImpl" %>
<%@ page import="com.app.dao.MedicineDAO" %>
<%@ page import="com.app.dao.MedicineDAOImpl" %>
<%@ page import="com.app.model.CartItem" %>
<%@ page import="com.app.model.Medicine" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Cart</title>
<link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-success">
    <a class="navbar-brand" href="#">Medical Store</a>
    <div class="ml-auto">
        <a href="customerDashboard.jsp" class="btn btn-light mr-2">Continue Shopping</a>
        <a href="LogoutServlet" class="btn btn-danger">Logout</a>
    </div>
</nav>

<div class="container mt-4">
    <h3 class="mb-4">Your Cart</h3>

    <%
    Integer customerId = (Integer) session.getAttribute("customerId");

    CartDAO dao = new CartDAOImpl();
    MedicineDAO medDao = new MedicineDAOImpl();

    List<CartItem> cartList = dao.getCartByCustomer(customerId);

    double grandTotal = 0;
    %>

    <table class="table table-bordered table-striped">
        <thead class="thead-dark">
            <tr>
                <th>Medicine ID</th>
                <th>Medicine Name</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Total</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <%
            if (cartList != null && !cartList.isEmpty()) {
                for (CartItem c : cartList) {
                    Medicine med = medDao.getMedicineById(c.getMedId());
                    String medName = med.getMedName();
                    double total = c.getPrice() * c.getQuantity();
                    grandTotal += total;
            %>
            <tr>
                <td><%= c.getMedId() %></td>
                <td><%= medName %></td>
                <td>₹ <%= c.getPrice() %></td>
                <td><%= c.getQuantity() %></td>
                <td>₹ <%= total %></td>
                <td>
                    <!-- Increase -->
                    <form action="<%= request.getContextPath() %>/UpdateCartServlet" method="post" style="display:inline;">
                        <input type="hidden" name="cartId" value="<%= c.getCartId() %>">
                        <input type="hidden" name="action" value="increase">
                        <button class="btn btn-success btn-sm">+</button>
                    </form>
                    <!-- Decrease -->
                    <form action="<%= request.getContextPath() %>/UpdateCartServlet" method="post" style="display:inline;">
                        <input type="hidden" name="cartId" value="<%= c.getCartId() %>">
                        <input type="hidden" name="action" value="decrease">
                        <button class="btn btn-warning btn-sm">-</button>
                    </form>
                    <!-- Remove -->
                    <form action="<%= request.getContextPath() %>/UpdateCartServlet" method="post" style="display:inline;">
                        <input type="hidden" name="cartId" value="<%= c.getCartId() %>">
                        <input type="hidden" name="action" value="remove">
                        <button class="btn btn-danger btn-sm">Remove</button>
                    </form>
                </td>
            </tr>
            <%  } %>
            <tr>
                <td colspan="4" class="text-right"><b>Grand Total</b></td>
                <td colspan="2"><b>₹ <%= grandTotal %></b></td>
            </tr>
            <% } else { %>
            <tr>
                <td colspan="6" class="text-center text-danger">Your Cart is Empty</td>
            </tr>
            <% } %>
        </tbody>
    </table>

    <!-- DELIVERY DETAILS -->
    <h4 class="mt-4">Delivery Details</h4>
    <form action="payment.jsp" method="post">
        <input type="hidden" name="customerId" value="<%= customerId %>">
        <div class="form-group">
            <label>Mobile</label>
            <input type="text" name="mobile" class="form-control" value="<%= session.getAttribute("customerPhone") != null ? session.getAttribute("customerPhone") : "" %>" required>
        </div>
        <div class="form-group">
            <label>Address</label>
            <textarea name="address" class="form-control" required></textarea>
        </div>
        <div class="form-group">
            <label>City</label>
            <input type="text" name="city" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Pincode</label>
            <input type="text" name="pincode" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-success btn-lg">Next: Payment</button>
    </form>
</div>
</body>
</html>