package com.app.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.app.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CustomerLoginServlet")
public class CustomerLoginServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		try {

			Connection con = DBConnection.getConnection();

			String sql = "SELECT * FROM customer WHERE email=? AND password=?";

			PreparedStatement pst = con.prepareStatement(sql);

			pst.setString(1, email);
			pst.setString(2, password);

			ResultSet rs = pst.executeQuery();

			if (rs.next()) {

				// LOGIN SUCCESS

				HttpSession session = request.getSession();
				
				// session.setAttribute("customerName", rs.getString("c_name"));

				session.setAttribute("customerId", rs.getInt("c_id")); // ⭐ IMPORTANT
				session.setAttribute("customerName", rs.getString("c_name"));
				session.setAttribute("customerEmail", rs.getString("email"));
				
				session.setAttribute("customerPhone", rs.getLong("phone"));

				response.sendRedirect("customerDashboard.jsp");

			} else {

				response.sendRedirect("customerLogin.jsp?error=Invalid Email or Password");

			}

		} catch (Exception e) {

			e.printStackTrace();

			response.sendRedirect("customerLogin.jsp?error=Server Error");

		}
	}
}