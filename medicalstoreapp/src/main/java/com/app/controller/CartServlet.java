package com.app.controller;

import java.io.IOException;

import com.app.dao.CartDAO;
import com.app.dao.CartDAOImpl;
import com.app.dao.MedicineDAO;
import com.app.dao.MedicineDAOImpl;
import com.app.model.CartItem;
import com.app.model.Medicine;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		int customerId = Integer.parseInt(request.getParameter("customerId"));
		int medId = Integer.parseInt(request.getParameter("medId"));
		int quantity = Integer.parseInt(request.getParameter("quantity"));
		double price = Double.parseDouble(request.getParameter("price"));

		CartItem item = new CartItem();
		item.setCustomerId(customerId);
		item.setMedId(medId);
		item.setQuantity(quantity);
		item.setPrice(price);

		CartDAO dao = new CartDAOImpl();
		boolean added = dao.addToCart(item);

		/* ===== REDUCE STOCK ===== */

		MedicineDAO medDao = new MedicineDAOImpl();
		Medicine med = medDao.getMedicineById(medId);

		int stock = med.getStockQuantity();

		if (stock > 0) {
			med.setStockQuantity(stock - quantity);
			medDao.updateMedicine(med);
		}

		/* ======================== */

		if (added) {
			response.sendRedirect("cart.jsp?success=Added to cart");
		} else {
			response.sendRedirect("customerDashboard.jsp?error=Failed");
		}
	}
}