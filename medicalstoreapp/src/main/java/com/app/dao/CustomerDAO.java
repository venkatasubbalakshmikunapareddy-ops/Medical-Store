package com.app.dao;

import com.app.model.Customer;

public interface CustomerDAO {
    boolean registerCustomer(Customer customer);
    Customer loginCustomer(String email, String password);
}