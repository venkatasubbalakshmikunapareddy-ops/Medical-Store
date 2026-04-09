package com.app.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CustomerRegisterServlet")
public class CustomerRegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");


        if(name == null || email == null || password == null || phone == null || address == null || 
           name.isEmpty() || email.isEmpty() || password.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            response.sendRedirect("customerRegister.jsp?error=Please+fill+all+fields");
            return;
        }

        Connection con = null;
        PreparedStatement pst = null;

        try {
            con = DBConnection.getConnection();
            if(con == null) {
                throw new Exception("Database connection is null!");
            }

            String sql = "INSERT INTO customer (c_name, email, password, phone, address ) VALUES (?, ?, ?, ?, ?)";
            pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setString(2, email);
            pst.setString(3, password);
            pst.setString(4, phone); // BIGINT column, but sending string works
            pst.setString(5, address);

            int row = pst.executeUpdate();
            System.out.println("Inserted rows: " + row); // Debug log

            if(row > 0) {
                response.sendRedirect("customerLogin.jsp?success=Registered+Successfully");
            } else {
                response.sendRedirect("customerRegister.jsp?error=Registration+Failed");
            }

        } catch (Exception e) {
            e.printStackTrace(); // Check Tomcat console → this is the exact error!
            response.sendRedirect("customerRegister.jsp?error=Server+Error");
        } finally {
            try { if(pst != null) pst.close(); } catch(Exception e) {}
            try { if(con != null) con.close(); } catch(Exception e) {}
        }
    }
}