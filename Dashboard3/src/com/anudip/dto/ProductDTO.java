package com.anudip.dto;

public class ProductDTO {
	private int id;
	private String product_name;
	private double price;
	private int quantity;
	private String description;
	
	public ProductDTO(int id, String product_name, double price, int quantity, String description) {
		super();
		this.id = id;
		this.product_name = product_name;
		this.price = price;
		this.quantity = quantity;
		this.description = description;
	}

	public ProductDTO(String product_name, double price, int quantity, String description) {
		super();
		this.product_name = product_name;
		this.price = price;
		this.quantity = quantity;
		this.description = description;
	}

	/**
	 * @return the id
	 */
	public int getId() {
		return id;
	}

	/**
	 * @return the product_name
	 */
	public String getProduct_name() {
		return product_name;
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
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * @param product_name the product_name to set
	 */
	public void setProduct_name(String product_name) {
		this.product_name = product_name;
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

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "ProductDTO [id=" + id + ", product_name=" + product_name + ", price=" + price + ", quantity=" + quantity
				+ ", description=" + description + "]";
	}

	
	
	
}
