package com.app.dao;

import com.app.model.Admin;

public interface AdminDAO {

	//Admin Login
    public Admin login(String email, String password);

    //Add new admin
    public boolean addAdmin(Admin admin);
    
    boolean registerAdmin(Admin admin);
}
