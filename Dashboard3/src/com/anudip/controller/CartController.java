package com.anudip.controller;

import com.anudip.dto.CartDTO;
import com.anudip.service.CartService;
import com.anudip.service.impl.CartServiceImpl;

public class CartController {

	CartService service = new CartServiceImpl();
	
	public boolean addProductToCart(CartDTO cart) {
		return service.addItem(cart);
	}
	
	public boolean deleteProductFromCart(int id) {
		return service.deleteItem(id);
	}
}
