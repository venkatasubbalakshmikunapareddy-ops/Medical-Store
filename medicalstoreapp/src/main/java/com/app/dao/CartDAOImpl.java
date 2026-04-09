package com.app.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.app.model.CartItem;
import com.app.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    @Override
    public boolean addToCart(CartItem cartItem) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();
            String query = "INSERT INTO cart(customer_id, med_id, quantity, price) VALUES(?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setInt(1, cartItem.getCustomerId());
            ps.setInt(2, cartItem.getMedId());
            ps.setInt(3, cartItem.getQuantity());
            ps.setDouble(4, cartItem.getPrice());
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean removeFromCart(int cartId) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();
            String query = "DELETE FROM cart WHERE cart_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, cartId);
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<CartItem> getCartByCustomer(int customerId) {
        List<CartItem> cartList = new ArrayList<>();
        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM cart WHERE customer_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            rs = ps.executeQuery();
            while (rs.next()) {
                CartItem item = new CartItem();
                item.setCartId(rs.getInt("cart_id"));
                item.setCustomerId(rs.getInt("customer_id"));
                item.setMedId(rs.getInt("med_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("price"));
                cartList.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cartList;
    }

    @Override
    public boolean clearCart(int customerId) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();
            String query = "DELETE FROM cart WHERE customer_id=?";
            ps = con.prepareStatement(query);
            ps.setInt(1, customerId);
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}