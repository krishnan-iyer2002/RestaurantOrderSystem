package com.anudip.service;

import com.anudip.dto.CartDTO;

public interface CartService {
	public boolean addItem(CartDTO cart);
	public boolean deleteItem(int id);
}
