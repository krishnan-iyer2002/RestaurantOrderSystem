package com.anudip.dao;

import com.anudip.dto.CartDTO;

public interface CartDao {
	public boolean addToCart(CartDTO cart);
	public boolean deleteFromCart(int id);
}
