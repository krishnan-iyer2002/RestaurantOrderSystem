package com.anudip.dto;

import java.time.LocalDate;

public class OrderDTO {
	private int id;
	private int user_id;
	private int product_id;
	private LocalDate order_date;
	private String order_status;
	private double price;
	private int quantity;
	/**
	 * @param id
	 * @param user_id
	 * @param product_id
	 * @param order_date
	 * @param order_status
	 * @param price
	 * @param quantity
	 */
	public OrderDTO(int id, int user_id, int product_id, LocalDate order_date, String order_status, double price,
			int quantity) {
		super();
		this.id = id;
		this.user_id = user_id;
		this.product_id = product_id;
		this.order_date = order_date;
		this.order_status = order_status;
		this.price = price;
		this.quantity = quantity;
	}
	/**
	 * @param user_id
	 * @param product_id
	 * @param order_date
	 * @param order_status
	 * @param price
	 * @param quantity
	 */
	public OrderDTO(int user_id, int product_id, LocalDate order_date, String order_status, double price,
			int quantity) {
		super();
		this.user_id = user_id;
		this.product_id = product_id;
		this.order_date = order_date;
		this.order_status = order_status;
		this.price = price;
		this.quantity = quantity;
	}
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @return the user_id
	 */
	public int getUser_id() {
		return user_id;
	}
	/**
	 * @return the product_id
	 */
	public int getProduct_id() {
		return product_id;
	}
	/**
	 * @return the order_date
	 */
	public LocalDate getOrder_date() {
		return order_date;
	}
	/**
	 * @return the order_status
	 */
	public String getOrder_status() {
		return order_status;
	}
	/**
	 * @return the price
	 */
	public double getPrice() {
		return price;
	}
	/**
	 * @return the quantity
	 */
	public int getQuantity() {
		return quantity;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}
	/**
	 * @param user_id the user_id to set
	 */
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	/**
	 * @param product_id the product_id to set
	 */
	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}
	/**
	 * @param order_date the order_date to set
	 */
	public void setOrder_date(LocalDate order_date) {
		this.order_date = order_date;
	}
	/**
	 * @param order_status the order_status to set
	 */
	public void setOrder_status(String order_status) {
		this.order_status = order_status;
	}
	/**
	 * @param price the price to set
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	/**
	 * @param quantity the quantity to set
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "OrderDTO [id=" + id + ", user_id=" + user_id + ", product_id=" + product_id + ", order_date="
				+ order_date + ", order_status=" + order_status + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
	
	
}
