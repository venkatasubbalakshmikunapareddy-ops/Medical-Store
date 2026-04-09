package com.app.controller;

import java.io.IOException;
import java.util.List;

import com.app.dao.CartDAO;
import com.app.dao.CartDAOImpl;
import com.app.dao.OrderDAO;
import com.app.dao.OrderDAOImpl;
import com.app.dao.OrderItemDAO;
import com.app.dao.OrderItemDAOImpl;
import com.app.model.CartItem;
import com.app.model.Order;
import com.app.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ GET SESSION
        HttpSession session = request.getSession();

        Integer customerId = (Integer) session.getAttribute("customerId");
        String customerName = (String) session.getAttribute("customerName");

        if (customerId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String paymentMode = request.getParameter("paymentMode");

        // ✅ Delivery details
        String mobile = request.getParameter("mobile");
        String address = request.getParameter("address") + ", "
                + request.getParameter("city") + " - "
                + request.getParameter("pincode");

        // ✅ Get cart items
        CartDAO cartDao = new CartDAOImpl();
        List<CartItem> cartItems = cartDao.getCartByCustomer(customerId);

        if (cartItems == null || cartItems.isEmpty()) {
            response.sendRedirect("cart.jsp?error=Your cart is empty");
            return;
        }

        double totalAmount = cartItems.stream()
                .mapToDouble(c -> c.getPrice() * c.getQuantity())
                .sum();

        // ✅ CREATE ORDER (FIXED)
        Order order = new Order();
        order.setCustomerId(customerId);
        order.setCustomerName(customerName); // 🔥 IMPORTANT
        order.setTotalAmount(totalAmount);
        order.setPaymentMode(paymentMode);
        order.setOrderStatus("Completed");
        order.setDeliveryAddress(address);
        order.setMobile(mobile);

        // ✅ SAVE ORDER
        OrderDAO orderDao = new OrderDAOImpl();
        boolean orderPlaced = orderDao.placeOrder(order);

        String cardNumber = request.getParameter("cardNumber");

        if (orderPlaced) {

            int orderId = order.getOrderId();
            OrderItemDAO itemDao = new OrderItemDAOImpl();

            // ✅ SAVE ORDER ITEMS
            for (CartItem c : cartItems) {
                OrderItem item = new OrderItem();
                item.setOrderId(orderId);
                item.setProductId(c.getMedId());
                item.setQuantity(c.getQuantity());
                item.setPrice(c.getPrice());
                item.setSubtotal(c.getPrice() * c.getQuantity());
                itemDao.addOrderItem(item);
            }

            // ✅ CLEAR CART
            cartDao.clearCart(customerId);

            // ✅ PAYMENT FLOW
            if ("CARD".equals(paymentMode)) {

                String maskedCard = "XXXX";
                if (cardNumber != null && cardNumber.length() >= 4) {
                    maskedCard = "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
                }

                request.setAttribute("cardNumber", maskedCard);
                request.getRequestDispatcher("cardSuccess.jsp").forward(request, response);
                return;

            } else {

                request.setAttribute("paymentMode", "COD");
                request.getRequestDispatcher("orderSuccess.jsp").forward(request, response);
                return;
            }

        } else {
            response.sendRedirect("cart.jsp?error=Failed to place order");
        }
    }
}