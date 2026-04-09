package com.app.dao;

import java.util.List;
import com.app.model.CartItem;

public interface CartDAO {
    boolean addToCart(CartItem cartItem);
    boolean removeFromCart(int cartId);
    List<CartItem> getCartByCustomer(int customerId);
    boolean clearCart(int customerId);
}