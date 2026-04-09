<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.app.model.Order, com.app.dao.OrderDAO, com.app.dao.OrderDAOImpl" %>

<%
OrderDAO orderDao = new OrderDAOImpl();
List<Order> allOrders = orderDao.getAllOrders();

String filterStatus = request.getParameter("status");

int pageSize = 10;
int currentPage = 1;

if(request.getParameter("page") != null){
    currentPage = Integer.parseInt(request.getParameter("page"));
}

List<Order> filteredOrders = new ArrayList<>();

for(Order o : allOrders){
    if(filterStatus == null || filterStatus.equals("") || o.getOrderStatus().equalsIgnoreCase(filterStatus)){
        filteredOrders.add(o);
    }
}

int totalOrders = filteredOrders.size();
int start = (currentPage - 1) * pageSize;
int end = Math.min(start + pageSize, totalOrders);

List<Order> pageOrders = filteredOrders.subList(start, end);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Orders</title>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body {
    background: linear-gradient(to right, #eef2f3, #dfe9f3);
    font-family: 'Segoe UI', sans-serif;
}

.header {
    background: linear-gradient(45deg, #007bff, #00c6ff);
    padding: 15px 20px;
    border-radius: 10px;
    color: white;
}

.card {
    border-radius: 15px;
    box-shadow: 0 6px 18px rgba(0,0,0,0.15);
}

.table th {
    background-color: #343a40;
    color: white;
}

.table tbody tr:hover {
    background-color: #f1f9ff;
    transition: 0.3s;
}

.badge {
    padding: 6px 12px;
    font-size: 12px;
    border-radius: 20px;
}

.btn-update {
    border-radius: 20px;
    padding: 4px 12px;
}

.pagination-btn {
    margin: 3px;
    border-radius: 20px;
}
</style>

</head>

<body>

<div class="container mt-4">

    <!-- 🔷 HEADER -->
    <div class="header d-flex justify-content-between align-items-center">
        <h4 class="mb-0">📦 Customer Orders</h4>
        <a href="adminDashboard.jsp" class="btn btn-light btn-sm">⬅ Dashboard</a>
    </div>

    <div class="card p-4 mt-3">

        <!-- 🔍 FILTER + PAGINATION TOP -->
        <div class="d-flex justify-content-between align-items-center mb-3">

            <!-- FILTER -->
            <form method="get" class="form-inline">
                <label class="mr-2 font-weight-bold">Filter Orders:</label>

                <select name="status" class="form-control mr-2">
                    <option value="">All</option>
                    <option value="Pending" <%= "Pending".equals(filterStatus) ? "selected" : "" %>>Pending</option>
                    <option value="Completed" <%= "Completed".equals(filterStatus) ? "selected" : "" %>>Completed</option>
                    <option value="Cancelled" <%= "Cancelled".equals(filterStatus) ? "selected" : "" %>>Cancelled</option>
                </select>

                <button type="submit" class="btn btn-primary btn-sm">Apply</button>
            </form>

            <!-- PAGINATION -->
            <div>
                <%
                int totalPages = (int) Math.ceil((double) totalOrders / pageSize);

                for(int i = 1; i <= totalPages; i++){
                %>

                    <a href="viewOrders.jsp?page=<%=i%>&status=<%=filterStatus != null ? filterStatus : ""%>"
                       class="btn btn-sm pagination-btn <%= (i == currentPage) ? "btn-primary" : "btn-outline-primary" %>">
                       <%=i%>
                    </a>

                <%
                }
                %>
            </div>

        </div>

        <!-- 📋 TABLE -->
        <table class="table table-bordered table-hover text-center">
            <thead>
                <tr>
                    <th>#ID</th>
                    <th>Customer</th>
                    <th>Name</th>
                    <th>Amount</th>
                    <th>Mode</th>
                    <th>Payment</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>

            <%
            for(Order o : pageOrders){

                String paymentMode = o.getPaymentMode();
                String paymentStatus = o.getPaymentStatus();

                if ("COD".equalsIgnoreCase(paymentMode)) {
                    if (paymentStatus == null || paymentStatus.equalsIgnoreCase("Completed")) {
                        paymentStatus = "Pending";
                    }
                } else {
                    paymentStatus = "Completed";
                }
            %>

            <tr>
                <td><b>#<%=o.getOrderId()%></b></td>
                <td><%=o.getCustomerId()%></td>
                <td><b><%=o.getCustomerName()%></b></td>
                <td>₹<%=o.getTotalAmount()%></td>

                <td>
                    <span class="badge badge-info"><%=paymentMode%></span>
                </td>

                <td>
                    <span class="badge <%= "Completed".equals(paymentStatus) ? "badge-success" : "badge-warning" %>">
                        <%=paymentStatus%>
                    </span>
                </td>

                <td>
                    <span class="badge 
                        <%= "Completed".equals(o.getOrderStatus()) ? "badge-success" :
                            "Pending".equals(o.getOrderStatus()) ? "badge-warning" : "badge-danger" %>">
                        <%=o.getOrderStatus()%>
                    </span>
                </td>

                <td>
                    <form action="UpdateOrderStatusServlet" method="post" class="form-inline justify-content-center">

                        <input type="hidden" name="orderId" value="<%=o.getOrderId()%>">

                        <select name="orderStatus" class="form-control form-control-sm mr-1">
                            <option value="Pending" <%= "Pending".equals(o.getOrderStatus()) ? "selected" : "" %>>Pending</option>
                            <option value="Completed" <%= "Completed".equals(o.getOrderStatus()) ? "selected" : "" %>>Completed</option>
                            <option value="Cancelled" <%= "Cancelled".equals(o.getOrderStatus()) ? "selected" : "" %>>Cancelled</option>
                        </select>

                        <select name="paymentStatus" class="form-control form-control-sm mr-1"
                            <%= "COD".equalsIgnoreCase(paymentMode) ? "" : "disabled" %>>

                            <option value="Pending" <%= "Pending".equals(paymentStatus) ? "selected" : "" %>>Pending</option>
                            <option value="Completed" <%= "Completed".equals(paymentStatus) ? "selected" : "" %>>Completed</option>
                        </select>

                        <button type="submit" class="btn btn-success btn-sm btn-update">Update</button>
                    </form>
                </td>
            </tr>

            <% } %>

            </tbody>
        </table>

    </div>

</div>

</body>
</html>