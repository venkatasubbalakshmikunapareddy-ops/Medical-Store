package com.app.controller;

import java.io.IOException;

import com.app.dao.OrderDAO;
import com.app.dao.OrderDAOImpl;
import com.app.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateOrderStatusServlet")
public class UpdateOrderStatusServlet extends HttpServlet {
    // private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int orderId = Integer.parseInt(request.getParameter("orderId"));
        String orderStatus = request.getParameter("orderStatus");
        String paymentStatus = request.getParameter("paymentStatus");

        OrderDAO dao = new OrderDAOImpl();
        Order order = dao.getOrderById(orderId);

        // 🔥 LOGIC
        if ("CARD".equalsIgnoreCase(order.getPaymentMode())) {
            paymentStatus = "Completed"; // always completed
        } else {
            if (paymentStatus == null) {
                paymentStatus = "Pending";
            }
        }

        dao.updateOrder(orderId, orderStatus, paymentStatus);

        response.sendRedirect("viewOrders.jsp");
    }
}