package com.app.dao;

import java.sql.*;
import com.app.model.Customer;
import com.app.util.DBConnection;

public class CustomerDAOImpl implements CustomerDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    @Override
    public boolean registerCustomer(Customer customer) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();
            String query = "INSERT INTO customer(c_name,email,password,phone,address) VALUES(?,?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.setString(3, customer.getPassword());
            ps.setString(4, customer.getPhone());
            ps.setString(5, customer.getAddress());
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) { e.printStackTrace(); }
        return status;
    }

    @Override
    public Customer loginCustomer(String email, String password) {
        Customer customer = null;
        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM customer WHERE email=? AND password=?";
            ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                customer = new Customer();
                customer.setCustomerId(rs.getInt("c_id"));
                customer.setName(rs.getString("c_name"));
                customer.setEmail(rs.getString("email"));
                customer.setPhone(rs.getString("phone"));
                customer.setAddress(rs.getString("address"));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return customer;
    }
}