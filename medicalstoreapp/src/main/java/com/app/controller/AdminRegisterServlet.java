package com.app.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.app.dao.AdminDAO;
import com.app.dao.AdminDAOImpl;
import com.app.model.Admin;

@WebServlet("/AdminRegisterServlet")
public class AdminRegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");

        Admin admin = new Admin();
        admin.setAdminName(name);
        admin.setEmail(email);
        admin.setPassword(password);
        admin.setPhone(phone);
        admin.setAddress(address);

        AdminDAO dao = new AdminDAOImpl();
        boolean registered = dao.registerAdmin(admin);

        if (registered) {
            response.sendRedirect("adminlogin.jsp?success=Registration successful");
        } else {
            response.sendRedirect("adminregister.jsp?error=Registration failed");
        }
    }
}