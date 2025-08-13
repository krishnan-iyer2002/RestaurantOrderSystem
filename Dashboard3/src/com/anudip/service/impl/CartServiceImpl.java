package com.anudip.service.impl;

import com.anudip.dao.CartDao;
import com.anudip.dao.impl.CartDaoImpl;
import com.anudip.dto.CartDTO;
import com.anudip.service.CartService;

public class CartServiceImpl implements CartService{
	
	CartDao cart1 = new CartDaoImpl();

	@Override
	public boolean addItem(CartDTO cart) {
		return cart1.addToCart(cart);
	}

	@Override
	public boolean deleteItem(int id) {
		return cart1.deleteFromCart(id);
	}

}
