package com.app.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.app.model.Order;
import com.app.model.OrderItem;
import com.app.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    // ✅ PLACE ORDER (FIXED WITH PAYMENT STATUS)
    @Override
    public boolean placeOrder(Order order) {
        boolean status = false;

        try {
            con = DBConnection.getConnection();

            String sql = "INSERT INTO orders(customer_id, customer_name, total_amount, payment_mode, payment_status, order_status, delivery_address, mobile) VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            // PAYMENT LOGIC
            String paymentStatus;

            if(order.getPaymentMode().equalsIgnoreCase("COD")){
                paymentStatus = "Pending";
            }else{
                paymentStatus = "Completed";
            }

            ps.setInt(1, order.getCustomerId());
            ps.setString(2, order.getCustomerName()); // ✅ IMPORTANT
            ps.setDouble(3, order.getTotalAmount());
            ps.setString(4, order.getPaymentMode());
            ps.setString(5, paymentStatus);
            ps.setString(6, order.getOrderStatus());
            ps.setString(7, order.getDeliveryAddress());
            ps.setString(8, order.getMobile());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    order.setOrderId(rs.getInt(1));
                    status = true;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ GET ORDERS BY CUSTOMER
    @Override
    public List<Order> getOrdersByCustomer(int customerId) {
        List<Order> orders = new ArrayList<>();

        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM orders WHERE customer_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setPaymentStatus(rs.getString("payment_status")); // ✅ FIX
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    // ✅ GET ALL ORDERS (FIXED)
    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM orders ORDER BY order_date DESC";
            ps = con.prepareStatement(query);
            rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setCustomerName(rs.getString("customer_name"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setPaymentStatus(rs.getString("payment_status")); // ✅ IMPORTANT
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }

    // ✅ OLD METHOD (KEEP OPTIONAL)
    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        boolean updated = false;

        try {
            con = DBConnection.getConnection();
            String query = "UPDATE orders SET order_status=? WHERE order_id=?";
            ps = con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();
            if (rows > 0)
                updated = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return updated;
    }

    // ✅ GET ORDER BY ID (NEW)
    @Override
    public Order getOrderById(int orderId) {

        Order order = null;

        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM orders WHERE order_id=?";
            ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setPaymentStatus(rs.getString("payment_status")); // ✅ FIX
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    // ✅ UPDATE ORDER + PAYMENT STATUS (NEW)
    @Override
    public boolean updateOrder(int orderId, String orderStatus, String paymentStatus) {

        boolean status = false;

        try {
            con = DBConnection.getConnection();

            String sql = "UPDATE orders SET order_status=?, payment_status=? WHERE order_id=?";
            ps = con.prepareStatement(sql);

            ps.setString(1, orderStatus);
            ps.setString(2, paymentStatus);
            ps.setInt(3, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ GET ITEMS BY ORDER ID
    @Override
    public List<OrderItem> getItemsByOrderId(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        try {
            con = DBConnection.getConnection();

            String query = "SELECT oi.*, m.med_name FROM order_items oi " +
                           "JOIN medicine m ON oi.med_id = m.med_id " +
                           "WHERE oi.order_id = ?";

            ps = con.prepareStatement(query);
            ps.setInt(1, orderId);
            rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem item = new OrderItem();

                item.setProductId(rs.getInt("med_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));
                item.setSubtotal(rs.getDouble("subtotal"));
                item.setProductName(rs.getString("med_name"));

                items.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return items;
    }

    // ✅ DATE RANGE FILTER
    @Override
    public List<Order> getOrdersByDateRange(String fromDate, String toDate) {

        List<Order> list = new ArrayList<>();

        try {
            con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders WHERE order_date BETWEEN ? AND ?";
            ps = con.prepareStatement(sql);

            ps.setString(1, fromDate);
            ps.setString(2, toDate);

            rs = ps.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setCustomerId(rs.getInt("customer_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setPaymentStatus(rs.getString("payment_status")); // ✅ FIX
                order.setOrderStatus(rs.getString("order_status"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}