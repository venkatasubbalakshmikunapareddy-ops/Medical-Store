package com.app.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.app.model.Admin;
import com.app.util.DBConnection;

public class AdminDAOImpl implements AdminDAO {

    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;

    @Override
    public Admin login(String email, String password) {
        Admin admin = null;
        try {
            con = DBConnection.getConnection();
            String query = "SELECT * FROM admin WHERE email=? AND password=?";
            ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);
            rs = ps.executeQuery();
            if (rs.next()) {
                admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setAdminName(rs.getString("admin_name"));
                admin.setEmail(rs.getString("email"));
                admin.setPhone(rs.getString("phone"));
                admin.setAddress(rs.getString("address"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return admin;
    }

    @Override
    public boolean addAdmin(Admin admin) {
        boolean status = false;
        try {
            con = DBConnection.getConnection();
            String query = "INSERT INTO admin(admin_name,email,password,phone,address) VALUES(?,?,?,?,?)";
            ps = con.prepareStatement(query);
            ps.setString(1, admin.getAdminName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            ps.setString(4, admin.getPhone());
            ps.setString(5, admin.getAddress());
            int rows = ps.executeUpdate();
            if (rows > 0) status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
    
    @Override
    public boolean registerAdmin(Admin admin) {
        boolean status = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "INSERT INTO admin(admin_name,email,password,phone,address) VALUES(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, admin.getAdminName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            ps.setString(4, admin.getPhone());
            ps.setString(5, admin.getAddress());
            int rows = ps.executeUpdate();
            if (rows > 0)
                status = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}