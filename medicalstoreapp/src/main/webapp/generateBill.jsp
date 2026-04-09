<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.app.model.CartItem, com.app.dao.CartDAO, com.app.dao.CartDAOImpl" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Generate Bill</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h3>Generate Bill</h3>
    <%
        CartDAO cartDao = new CartDAOImpl();
        int customerId = (Integer)session.getAttribute("customerId");
        List<CartItem> cartItems = cartDao.getCartByCustomer(customerId);
        double total = 0;
        if(cartItems.isEmpty()){
    %>
        <p class="text-danger">Cart is empty! Cannot generate bill.</p>
    <%
        } else {
    %>
    <table class="table table-bordered table-striped">
        <thead class="thead-dark">
            <tr>
                <th>Medicine</th>
                <th>Price</th>
                <th>Quantity</th>
                <th>Subtotal</th>
            </tr>
        </thead>
        <tbody>
            <%
                for(CartItem item : cartItems){
                    double subtotal = item.getPrice() * item.getQuantity();
                    total += subtotal;
            %>
            <tr>
                <td><%=item.getMedName()%></td>
                <td><%=item.getPrice()%></td>
                <td><%=item.getQuantity()%></td>
                <td><%=subtotal%></td>
            </tr>
            <% } %>
            <tr>
                <td colspan="3" class="text-right"><strong>Total</strong></td>
                <td><strong><%=total%></strong></td>
            </tr>
        </tbody>
    </table>
    <form action="PlaceOrderServlet" method="post">
        <input type="hidden" name="totalAmount" value="<%=total%>">
        <label>Payment Mode:</label>
        <select name="paymentMode" class="form-control mb-2" required>
            <option value="Cash">Cash</option>
            <option value="Card">Card</option>
            <option value="Online">Online</option>
        </select>
        <button type="submit" class="btn btn-success">Place Order & Generate Bill</button>
    </form>
    <% } %>
</div>
</body>
</html>