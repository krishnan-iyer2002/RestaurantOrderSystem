package com.anudip.controller;

import com.anudip.service.OrderService;
import com.anudip.service.impl.OrderServiceImpl;

public class OrderController {
	
	private OrderService orderService = new OrderServiceImpl();
	
	public boolean bookOrder(int userID) {
		return orderService.bookOrder(userID);
	}
	
	public boolean cancelOrder(int id) {
		return orderService.deleteOrder(id);
	}
}
