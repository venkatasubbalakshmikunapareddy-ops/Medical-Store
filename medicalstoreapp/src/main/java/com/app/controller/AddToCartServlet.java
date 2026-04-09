package com.app.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.app.dao.MedicineDAO;
import com.app.dao.MedicineDAOImpl;
import com.app.model.Medicine;
import com.app.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();

		Integer customerId = (Integer) session.getAttribute("customerId");

		if (customerId == null) {
			response.sendRedirect("customerLogin.jsp");
			return;
		}

		try {
			
			System.out.println("medId = " + request.getParameter("med_id"));
			System.out.println("quantity = " + request.getParameter("quantity"));
			System.out.println("customerId = " + session.getAttribute("customerId"));
			
			// ✅ Get correct parameters
			int med_Id = Integer.parseInt(request.getParameter("med_id")); 
			int quantity = Integer.parseInt(request.getParameter("quantity"));

			// ✅ Get medicine details
			MedicineDAO dao = new MedicineDAOImpl();
			Medicine med = dao.getMedicineById(med_Id);

			double price = med.getPrice();

			// ✅ INSERT INTO DATABASE
			Connection con = DBConnection.getConnection();

			String sql = "INSERT INTO cart(customer_id, med_id, quantity, price) VALUES (?, ?, ?, ?)";

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, customerId);
			ps.setInt(2, med_Id);
			ps.setInt(3, quantity);
			ps.setDouble(4, price);

			ps.executeUpdate();

			// ✅ Reduce stock
			int currentStock = med.getStockQuantity();
			if (currentStock >= quantity) {
				med.setStockQuantity(currentStock - quantity);
				dao.updateMedicine(med);
			}

			response.sendRedirect("cart.jsp");

		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("ERROR: " + e.getMessage());
		}
	}

}