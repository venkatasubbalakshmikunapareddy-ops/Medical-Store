package com.app.controller;

import java.io.IOException;
import java.util.List;

import com.app.dao.CartDAO;
import com.app.dao.CartDAOImpl;
import com.app.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CardPaymentServlet")   // 🔥 MUST BE EXACT
public class CardPaymentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Integer customerId = (Integer) request.getSession().getAttribute("customerId");

        CartDAO cartDao = new CartDAOImpl();
        List<CartItem> cartItems = cartDao.getCartByCustomer(customerId);

        double totalAmount = cartItems.stream()
                .mapToDouble(c -> c.getPrice() * c.getQuantity())
                .sum();

        request.setAttribute("totalAmount", totalAmount);

        request.setAttribute("mobile", request.getParameter("mobile"));
        request.setAttribute("address", request.getParameter("address"));
        request.setAttribute("city", request.getParameter("city"));
        request.setAttribute("pincode", request.getParameter("pincode"));

        request.setAttribute("cardNumber", request.getParameter("cardNumber"));

        request.getRequestDispatcher("confirmPayment.jsp").forward(request, response);
    }
}