package com.anudip.dao;

public interface OrderDao {
	public boolean bookOrderFromCart(int userID);
	public boolean deleteOrder(int id);
}
