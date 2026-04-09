package com.app.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.app.model.OrderItem;
import com.app.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    @Override
    public boolean addOrderItem(OrderItem item) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();

            String query = "INSERT INTO order_items(order_id, med_id, quantity, price, subtotal) VALUES(?,?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getProductId());   // med_id
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getPrice());
            ps.setDouble(5, item.getQuantity() * item.getPrice()); // subtotal

            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = true;

                // Reduce stock automatically
                updateStock(item.getProductId(), item.getQuantity());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<OrderItem> getItemsByOrderId(int orderId) {
        List<OrderItem> items = new ArrayList<>();
        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM order_items WHERE order_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, orderId);
            rs = ps.executeQuery();
            while (rs.next()) {
                OrderItem item = new OrderItem();
                item.setOrderItemId(rs.getInt("order_item"));
                item.setOrderId(rs.getInt("order_id"));
                item.setProductId(rs.getInt("med_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));
                items.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return items;
    }

    @Override
    public boolean updateStock(int medId, int quantity) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();

            // Reduce stock in medicine table
            String query = "UPDATE medicine SET stock_quantity = stock_quantity - ? WHERE med_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, quantity);
            ps.setInt(2, medId);

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}