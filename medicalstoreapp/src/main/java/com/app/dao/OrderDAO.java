package com.app.dao;

import java.util.List;

import com.app.model.Order;
import com.app.model.OrderItem;

public interface OrderDAO {

    boolean placeOrder(Order order);

    List<Order> getOrdersByCustomer(int customerId);

    List<Order> getAllOrders();

    boolean updateOrderStatus(int orderId, String status);

    // ADD THIS METHOD
    List<Order> getOrdersByDateRange(String fromDate, String toDate);
    
    List<OrderItem> getItemsByOrderId(int orderId);
    
    Order getOrderById(int orderId);

    boolean updateOrder(int orderId, String orderStatus, String paymentStatus);

}