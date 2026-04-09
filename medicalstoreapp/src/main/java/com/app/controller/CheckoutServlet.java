package com.app.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String pincode = request.getParameter("pincode");

        HttpSession session = request.getSession();
        Integer customerId = (Integer) session.getAttribute("customerId");

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO orders(customer_id,mobile,address,city,pincode) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, customerId);
            ps.setString(2, mobile);
            ps.setString(3, address);
            ps.setString(4, city);
            ps.setString(5, pincode);

            ps.executeUpdate();

            response.sendRedirect("orderSuccess.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}