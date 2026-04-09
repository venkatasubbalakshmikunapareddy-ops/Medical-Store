package com.app.dao;

import java.util.List;
import com.app.model.OrderItem;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem item);                     // Add one item to an order
    List<OrderItem> getItemsByOrderId(int orderId);          // Retrieve all items for a specific order
    boolean updateStock(int medId, int quantity);            // Reduce stock after order is placed
}