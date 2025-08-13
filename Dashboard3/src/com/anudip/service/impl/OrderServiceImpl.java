package com.anudip.service.impl;

import com.anudip.dao.OrderDao;
import com.anudip.dao.impl.OrderDaoImpl;
import com.anudip.service.OrderService;

public class OrderServiceImpl implements OrderService {
	
	private OrderDao orderdao = new OrderDaoImpl();

	@Override
	public boolean bookOrder(int userID) {
		return orderdao.bookOrderFromCart(userID);
	}

	@Override
	public boolean deleteOrder(int id) {
		return orderdao.deleteOrder(id);
	}

}
