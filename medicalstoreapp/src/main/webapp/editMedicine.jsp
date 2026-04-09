<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.app.model.Medicine, com.app.dao.MedicineDAO, com.app.dao.MedicineDAOImpl" %>

<%
    int medId = Integer.parseInt(request.getParameter("id"));
    MedicineDAO dao = new MedicineDAOImpl();
    Medicine med = dao.getMedicineById(medId);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Medicine</title>

<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">

<style>
body {
    background: linear-gradient(to right, #eef2f3, #dfe9f3);
    font-family: 'Segoe UI', sans-serif;
}

.header {
    background: linear-gradient(45deg, #6a11cb, #2575fc);
    padding: 15px 20px;
    border-radius: 10px;
    color: white;
}

.card {
    border-radius: 15px;
    box-shadow: 0 6px 18px rgba(0,0,0,0.15);
}

.form-control {
    border-radius: 20px;
}

textarea {
    border-radius: 15px;
}

.btn-custom {
    border-radius: 25px;
    padding: 8px 20px;
}
</style>

</head>

<body>

<div class="container mt-4">

    <!-- 🔷 HEADER -->
    <div class="header d-flex justify-content-between align-items-center">
        <h4 class="mb-0">✏ Edit Medicine</h4>
        <a href="adminDashboard.jsp" class="btn btn-light btn-sm">⬅ Dashboard</a>
    </div>

    <div class="card p-4 mt-3">

        <form action="<%=request.getContextPath()%>/UpdateMedicine" method="post">

            <input type="hidden" name="medId" value="<%=med.getMedId()%>">

            <div class="row">

                <!-- LEFT SIDE -->
                <div class="col-md-6">

                    <div class="form-group">
                        <label>Medicine Name</label>
                        <input type="text" name="medName" class="form-control"
                            value="<%=med.getMedName()%>" required>
                    </div>

                    <div class="form-group">
                        <label>Category ID</label>
                        <input type="number" name="categoryId" class="form-control"
                            value="<%=med.getCategoryId()%>" required>
                    </div>

                    <div class="form-group">
                        <label>Supplier ID</label>
                        <input type="number" name="supplierId" class="form-control"
                            value="<%=med.getSupplierId()%>" required>
                    </div>

                    <div class="form-group">
                        <label>Batch Number</label>
                        <input type="text" name="batchNo" class="form-control"
                            value="<%=med.getBatchNo()%>" required>
                    </div>

                </div>

                <!-- RIGHT SIDE -->
                <div class="col-md-6">

                    <div class="form-group">
                        <label>Manufacture Date</label>
                        <input type="date" name="manufactureDate" class="form-control"
                            value="<%= med.getManufactureDate()!=null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(med.getManufactureDate()) : "" %>">
                    </div>

                    <div class="form-group">
                        <label>Expiry Date</label>
                        <input type="date" name="expiryDate" class="form-control"
                            value="<%= med.getExpiryDate()!=null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(med.getExpiryDate()) : "" %>" required>
                    </div>

                    <div class="form-group">
                        <label>Price (₹)</label>
                        <input type="number" step="0.01" name="price" class="form-control"
                            value="<%=med.getPrice()%>" required>
                    </div>

                    <div class="form-group">
                        <label>Stock Quantity</label>
                        <input type="number" name="stockQuantity" class="form-control"
                            value="<%=med.getStockQuantity()%>" required>
                    </div>

                </div>

            </div>

            <!-- DESCRIPTION -->
            <div class="form-group">
                <label>Description</label>
                <textarea name="description" class="form-control" rows="3">
<%=med.getDescription()%>
                </textarea>
            </div>

            <!-- BUTTONS -->
            <div class="text-center mt-3">
                <button type="submit" class="btn btn-primary btn-custom">
                    Update Medicine
                </button>

                <a href="manageMedicines.jsp" class="btn btn-secondary btn-custom ml-2">
                    Cancel
                </a>
            </div>

        </form>

    </div>

</div>

</body>
</html>