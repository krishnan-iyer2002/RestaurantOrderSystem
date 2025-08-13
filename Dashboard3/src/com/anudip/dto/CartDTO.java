package com.anudip.dto;

public class CartDTO {
	private int id;
	private int food_id;
	private int user_id;
	private int quantity;
	/**
	 * @param id
	 * @param food_id
	 * @param user_id
	 * @param quantity
	 */
	public CartDTO(int id, int food_id, int user_id, int quantity) {
		super();
		this.id = id;
		this.food_id = food_id;
		this.user_id = user_id;
		this.quantity = quantity;
	}
	/**
	 * @param food_id
	 * @param user_id
	 * @param quantity
	 */
	public CartDTO(int food_id, int user_id, int quantity) {
		super();
		this.food_id = food_id;
		this.user_id = user_id;
		this.quantity = quantity;
	}
	
	
	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}
	/**
	 * @return the food_id
	 */
	public int getFood_id() {
		return food_id;
	}
	/**
	 * @return the user_id
	 */
	public int getUser_id() {
		return user_id;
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
	 * @param food_id the food_id to set
	 */
	public void setFood_id(int food_id) {
		this.food_id = food_id;
	}
	/**
	 * @param user_id the user_id to set
	 */
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	/**
	 * @param quantity the quantity to set
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	@Override
	public String toString() {
		return "CartDTO [id=" + id + ", food_id=" + food_id + ", user_id=" + user_id + ", quantity=" + quantity + "]";
	}	
}
