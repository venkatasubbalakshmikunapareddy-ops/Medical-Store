<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.app.model.Order, com.app.dao.OrderDAO, com.app.dao.OrderDAOImpl" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sales Report</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h3>Sales Report</h3>
    <form method="get" action="salesReport.jsp" class="form-inline mb-3">
        <label class="mr-2">From:</label>
        <input type="date" name="fromDate" class="form-control mr-2" required>
        <label class="mr-2">To:</label>
        <input type="date" name="toDate" class="form-control mr-2" required>
        <button type="submit" class="btn btn-primary">Filter</button>
    </form>
    <%
        String fromDate = request.getParameter("fromDate");
        String toDate = request.getParameter("toDate");
        if(fromDate != null && toDate != null){
            OrderDAO orderDao = new OrderDAOImpl();
            List<Order> orders = orderDao.getOrdersByDateRange(fromDate, toDate); // implement in DAO
            double totalSales = 0;
            if(!orders.isEmpty()){
    %>
    <table class="table table-bordered table-striped">
        <thead class="thead-dark">
            <tr>
                <th>Order ID</th>
                <th>Customer ID</th>
                <th>Total Amount</th>
                <th>Order Date</th>
                <th>Status</th>
            </tr>
        </thead>
        <tbody>
            <%
                for(Order o : orders){
                    totalSales += o.getTotalAmount();
            %>
            <tr>
                <td><%=o.getOrderId()%></td>
                <td><%=o.getCustomerId()%></td>
                <td><%=o.getTotalAmount()%></td>
                <td><%=o.getOrderDate()%></td>
                <td><%=o.getOrderStatus()%></td>
            </tr>
            <% } %>
            <tr>
                <td colspan="2" class="text-right"><strong>Total Sales</strong></td>
                <td colspan="3"><strong><%=totalSales%></strong></td>
            </tr>
        </tbody>
    </table>
    <%
            } else {
    %>
        <p class="text-danger">No sales found for selected date range.</p>
    <%
            }
        }
    %>
</div>
</body>
</html>