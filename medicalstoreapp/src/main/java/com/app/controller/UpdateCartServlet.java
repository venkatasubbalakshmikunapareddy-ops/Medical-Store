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

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int cartId = Integer.parseInt(request.getParameter("cartId"));
		String action = request.getParameter("action");

		try {

			Connection con = DBConnection.getConnection();

			if ("increase".equals(action)) {

				String sql = "UPDATE cart SET quantity = quantity + 1 WHERE cart_id=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, cartId);
				ps.executeUpdate();

			} else if ("decrease".equals(action)) {

				String sql = "UPDATE cart SET quantity = quantity - 1 WHERE cart_id=? AND quantity > 1";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, cartId);
				ps.executeUpdate();

			} else if ("remove".equals(action)) {

				String sql = "DELETE FROM cart WHERE cart_id=?";
				PreparedStatement ps = con.prepareStatement(sql);
				ps.setInt(1, cartId);
				ps.executeUpdate();

			}

			response.sendRedirect("cart.jsp");

		} catch (Exception e) {

			e.printStackTrace();

		}

	}
}