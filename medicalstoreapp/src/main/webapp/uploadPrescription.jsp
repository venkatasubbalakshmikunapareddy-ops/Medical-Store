<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Upload Prescription</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h3>Upload Prescription</h3>
    <form action="UploadPrescriptionServlet" method="post" enctype="multipart/form-data">
        <div class="form-group">
            <label>Doctor Name</label>
            <input type="text" name="doctorName" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Hospital Name</label>
            <input type="text" name="hospitalName" class="form-control" required>
        </div>
        <div class="form-group">
            <label>Prescription File</label>
            <input type="file" name="prescriptionFile" class="form-control-file" accept=".pdf,.jpg,.png" required>
        </div>
        <button type="submit" class="btn btn-primary">Upload</button>
    </form>
</div>
</body>
</html>