<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Customer Login</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
<style>
body { background-color: #f8f9fa; }
.login-container { margin-top: 100px; }
.card { padding: 20px; }
</style>
</head>
<body>
<div class="container login-container">
    <div class="row justify-content-center">
        <div class="col-md-5">
            <div class="card shadow">
                <h3 class="text-center mb-4">Customer Login</h3>

                <% String error = request.getParameter("error");
                   String success = request.getParameter("success");
                   if(error != null){ %>
                       <div class="alert alert-danger"><%= error %></div>
                <% } else if(success != null){ %>
                       <div class="alert alert-success"><%= success %></div>
                <% } %>

                <form action="CustomerLoginServlet" method="post">
                    <div class="form-group">
                        <label>Email address</label>
                        <input type="email" name="email" class="form-control" placeholder="Enter email" required>
                    </div>
                    <div class="form-group">
                        <label>Password</label>
                        <input type="password" name="password" class="form-control" placeholder="Enter password" required>
                    </div>
                    <button type="submit" class="btn btn-primary btn-block">Login</button>
                </form>

            </div>
        </div>
    </div>
</div>
</body>
</html>